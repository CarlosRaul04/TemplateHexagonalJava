package com.neos.service.adapter.out.postgres;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.neos.service.domain.User;

@Repository
public interface UserRepositoryPostgres extends JpaRepository<User, Long> {
}
