package com.cibertec.springcloud.msvc_clients.service;

import java.util.List;
import java.util.Optional;

import com.cibertec.springcloud.msvc_clients.model.Clients;

public interface ClientsService {

    List<Clients> findALL();

    Optional<Clients> findById(Long id);

}
