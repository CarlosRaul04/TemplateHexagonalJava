package com.neos.service.domain.port;

import java.util.List;
import java.util.Optional;

import com.neos.service.domain.User;

public interface UserPort {
  List<User> findAll();

  Optional<User> findById(Long id);

  User save(User user);
}
