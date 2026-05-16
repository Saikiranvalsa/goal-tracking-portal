package com.atomquest.goalportal.repository;

import com.atomquest.goalportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}