package com.neos.pms.infrastructure.adapter.out.mysql;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.neos.pms.infrastructure.persistence.entity.UserEntity;
import com.neos.pms.infrastructure.persistence.mapper.UserEntityMapper;
import com.neos.pms.infrastructure.persistence.repository.UserRepositoryMysql;
import org.springframework.stereotype.Component;

import com.neos.pms.domain.model.User;
import com.neos.pms.application.port.out.UserPort;

@Component
public class MysqlUserAdapter implements UserPort {

  private final UserRepositoryMysql userRepository;
  private final UserEntityMapper userEntityMapper;

  public MysqlUserAdapter(UserRepositoryMysql userRepository, UserEntityMapper userEntityMapper) {
    this.userRepository = userRepository;
    this.userEntityMapper = userEntityMapper;
  }

  @Override
  public List<User> findAll() {
    return userRepository.findAll().stream()
            .map(userEntityMapper::toDomain)
            .collect(Collectors.toList());
  }

  @Override
  public Optional<User> findById(Long id) {
    return userRepository.findById(id)
            .map(userEntityMapper::toDomain);
  }

  @Override
  public User save(User user) {
    UserEntity entity = userEntityMapper.toEntity(user);
    UserEntity savedEntity = userRepository.save(entity);
    return userEntityMapper.toDomain(savedEntity);
  }
}