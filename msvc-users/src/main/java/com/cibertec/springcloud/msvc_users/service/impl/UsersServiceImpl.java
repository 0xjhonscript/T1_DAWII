package com.cibertec.springcloud.msvc_users.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.core.env.Environment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cibertec.springcloud.msvc_users.entity.Users;
import com.cibertec.springcloud.msvc_users.repository.UsersRepository;
import com.cibertec.springcloud.msvc_users.service.UsersService;

@Service
public class UsersServiceImpl implements UsersService {

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private Environment environment;

    @Override
    public List<Users> findAll() {
        return ((List<Users>) usersRepository.findAll()).stream().map(product -> {
            product.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
            return product;
        }).collect(Collectors.toList());
    }

    @Override
    public Optional<Users> findById(Long id) {
        return usersRepository.findById(id).map(product -> {
            product.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
            return product;
        });
    }

}