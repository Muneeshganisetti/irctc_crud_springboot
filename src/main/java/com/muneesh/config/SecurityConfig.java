    package com.muneesh.config;

     import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;
    import org.springframework.security.authentication.AuthenticationManager;
    import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
    import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
    import org.springframework.security.config.annotation.web.builders.HttpSecurity;
     import org.springframework.security.config.http.SessionCreationPolicy;
    import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.security.web.SecurityFilterChain;
    import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
     import org.springframework.web.client.RestTemplate;

    @Configuration
    @EnableMethodSecurity(prePostEnabled = true)
    public class SecurityConfig {
        @Autowired
        private JwtAuthenticationFilter filter;


        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
            http
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> auth
                            .requestMatchers("/api/signup", "/api/login","/trains/search","api/external").permitAll()
                            .requestMatchers("/trains/add","/trains/update/**","/trains/delete/**",
                                    "/stations/update/**","/stations/add","/stations/delete/**").hasRole("ADMIN")
                            .requestMatchers( "/stations/all").hasAnyRole("ADMIN","USER")
                                .anyRequest().authenticated()
                     )

                    .httpBasic(basic -> basic.disable())
                    .formLogin(f -> f.disable())
                    .sessionManagement(session -> session
                            .sessionCreationPolicy(SessionCreationPolicy.STATELESS));
                http.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);

            return http.build();
        }

        @Bean
        public PasswordEncoder encoder() {
            return new BCryptPasswordEncoder();
        }
        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
            return authConfig.getAuthenticationManager();
        }
        @Bean
        public RestTemplate template() {
            return new RestTemplate();
        }

    }
