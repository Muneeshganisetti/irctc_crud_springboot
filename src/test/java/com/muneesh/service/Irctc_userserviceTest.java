package com.muneesh.service;

import com.muneesh.Repository.IrctcUserRepository;
import com.muneesh.config.Jwt;
import com.muneesh.dto.Irctc_loginRequest;
import com.muneesh.dto.Irctc_userRequest;
import com.muneesh.dto.LoginResponse;
import com.muneesh.entity.Irctc_users;
import com.muneesh.enums.Role;
import com.mysql.cj.x.protobuf.MysqlxDatatypes;
import net.bytebuddy.dynamic.DynamicType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class Irctc_userserviceTest {

    @Mock
    IrctcUserRepository userRepository;
    @Mock
    private PasswordEncoder encode;

    @Mock
    private Jwt jwt;
    @InjectMocks
    private Irctc_userservice userService;

    @Test
    public void registerUser_success(){
        when(userRepository.findByUserid(Mockito.anyString())).thenReturn(Optional.empty());
        when(encode.encode(Mockito.anyString())).thenReturn("encodedPassword");


        Irctc_userRequest request = new Irctc_userRequest();
        request.setUserid("testuser");
        request.setFirstname("Test");
        request.setLastname("User");
        request.setPassword("password");
        request.setRole(Role.USER);

        userService.registeruser(request);

        verify(userRepository).save(any());
    }
    @Test
    public void registerUser_userIdExist(){
        Irctc_userRequest request = new Irctc_userRequest();
        request.setUserid("existingUser");

        Optional<Irctc_users>  existing = Optional.of(new Irctc_users());
        when(userRepository.findByUserid("existingUser")).thenReturn(existing);


        String response = userService.registeruser(request);


        assertEquals("user id already exists",response);

    }
    @Test
    public void loginusernotfound(){
     Irctc_loginRequest request = new Irctc_loginRequest();
        request.setUserid("nonExistingUser");

        Optional<Irctc_users> existing = Optional.empty();
        when(userRepository.findByUserid("nonExistingUser")).thenReturn(existing);

         userService.loginUser(request);
        verify(userRepository).findByUserid("nonExistingUser");
    }
   @Test
    public void loginUserFound(){
        Irctc_loginRequest request = new Irctc_loginRequest();
        request.setUserid("existingUser");

        Irctc_users users = new Irctc_users();
       users.setUserid("existingUser");

       when(userRepository.findByUserid("existingUser")).thenReturn(Optional.of(users));
       userService.loginUser(request);
         verify(userRepository).findByUserid("existingUser");
    }

  @Test
    public void invalidPassword(){

        Irctc_loginRequest request = new Irctc_loginRequest();
        request.setUserid("existingUser");
        request.setPassword("invalidPassword");

      Irctc_users users = new Irctc_users();
      users.setUserid("existingUser");
      users.setPassword("encodedPassword");
      when(userRepository.findByUserid("existingUser")).thenReturn(Optional.of(users));
      when(encode.matches("invalidPassword","encodedPassword")).thenReturn(false);
      LoginResponse response = userService.loginUser(request);

  assertEquals("invalid password",response.getMessage());
  verify(encode).matches("invalidPassword","encodedPassword");
}
@Test
 public void validPassword() {
    Irctc_loginRequest request = new Irctc_loginRequest();
    request.setUserid("existingUser");
    request.setPassword("validPassword");

    Irctc_users users = new Irctc_users();
    users.setUserid("existingUser");
    users.setPassword("encodedPassword");
    users.setRole(Role.USER);


    when(userRepository.findByUserid("existingUser")).thenReturn(Optional.of(users));
    when(encode.matches("validPassword", "encodedPassword")).thenReturn(true);
    try (MockedStatic<Jwt> jwtMock = Mockito.mockStatic(Jwt.class)) {

        long expiry = 24 * 60 * 60 * 1000;

        jwtMock.when(() ->
                Jwt.generateToken("existingUser", Role.USER, expiry)
        ).thenReturn("dummyToken123");
        LoginResponse response = userService.loginUser(request);
        assertEquals("Login Successfully", response.getMessage());

    }

}
       @Test
      public void idIsGetting(){
        Irctc_loginRequest request =  new Irctc_loginRequest();
        request.setUserid("existing");

        Irctc_users users = new Irctc_users();
        users.setUserid("existing");

        when(userRepository.findByUserid("existing")).thenReturn(Optional.of(users));
        Irctc_users result = userService.getByUserid("existing");
        verify(userRepository).findByUserid("existing");

        assertNotNull(result);
        assertEquals("existing",result.getUserid());

      }


}