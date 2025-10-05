package com.cibertec.springcloud.msvc_clients.model;

import java.time.LocalDate;

public record Users(Long id, String dni, String nombres, String apellidos, LocalDate nacimiento) {

}

