package com.batch.boot.projectlogin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.batch.boot.projectlogin.entity.Users;
@Repository
public interface UsersRepository extends JpaRepository<Users, String> {

}
