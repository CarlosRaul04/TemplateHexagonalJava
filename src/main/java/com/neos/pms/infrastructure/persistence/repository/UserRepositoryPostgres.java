package com.neos.pms.infrastructure.persistence.repository;

import com.neos.pms.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositoryPostgres extends JpaRepository<UserEntity, Long> {
}
