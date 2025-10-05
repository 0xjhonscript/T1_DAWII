package com.cibertec.springcloud.msvc_clients.model;

public record Clients(
    Users users,
    int quantity,
    String usuario,
    String contrasenia
) { }
