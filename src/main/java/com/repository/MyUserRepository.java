package com.repository;

import com.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MyUserRepository extends JpaRepository<Users,Integer>{
    Users findByUsername(String username);
}
