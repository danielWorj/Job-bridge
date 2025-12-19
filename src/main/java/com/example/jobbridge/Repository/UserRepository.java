package com.example.jobbridge.Repository;


import com.example.jobbridge.Entity.User.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {
}
