package com.neos.service.adapter.out.mysql;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.neos.service.domain.User;

@Repository
public interface UserRepositoryMysql extends JpaRepository<User, Long>{
  
}
