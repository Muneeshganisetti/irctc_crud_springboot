package com.muneesh.Repository;

import com.muneesh.entity.Irctc_users;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;




@Repository
public interface IrctcUserRepository extends JpaRepository<Irctc_users,Long> {
Optional<Irctc_users> findByUserid(String userid);

boolean existsByUserid(String userid);
}
