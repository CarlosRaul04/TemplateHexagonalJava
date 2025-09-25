package com.neos.service.adapter.out.mysql;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.neos.service.domain.User;
import com.neos.service.domain.port.UserPort;

@Component
public class MysqlUserAdapter implements UserPort {

  private final UserRepositoryMysql userRepository;

  public MysqlUserAdapter(UserRepositoryMysql userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public List<User> findAll() {
    return userRepository.findAll();
  }

  @Override
  public Optional<User> findById(Long id) {
    return userRepository.findById(id);
  }

  @Override
  public User save(User user) {
    return userRepository.save(user);
  }
}