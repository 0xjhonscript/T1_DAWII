package com.cibertec.springcloud.msvc_users.service;

import java.util.List;
import java.util.Optional;

import com.cibertec.springcloud.msvc_users.entity.Users;

public interface UsersService {
    List<Users> findAll();
    Optional<Users> findById(Long id);
}
