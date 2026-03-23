package com.founderlink.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.founderlink.userservice.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{

}
