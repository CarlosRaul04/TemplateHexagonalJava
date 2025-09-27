package com.neos.pms.application.port.out;

import java.util.List;
import java.util.Optional;

import com.neos.pms.domain.model.User;

public interface UserPort {
  List<User> findAll();

  Optional<User> findById(Long id);

  User save(User user);
}
