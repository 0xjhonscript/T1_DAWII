package com.cibertec.springcloud.msvc_clients.service.impl;

import java.text.Normalizer;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cibertec.springcloud.msvc_clients.client.UserFeignClient;
import com.cibertec.springcloud.msvc_clients.model.Clients;
import com.cibertec.springcloud.msvc_clients.model.Users;
import com.cibertec.springcloud.msvc_clients.service.ClientsService;

@Service
public class ClientsServiceImpl implements ClientsService {

    @Autowired
    private UserFeignClient userFeignClient;

    private final Random random = new Random();

    @Override
    public List<Clients> findALL() {
        return userFeignClient.list().getBody().stream()
                .map(u -> new Clients(
                        u,
                        random.nextInt(10), // quantity (si tu profe lo mantiene)
                        generarUsuario(u.nombres(), u.apellidos()),
                        generarContrasenia(8)
                ))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Clients> findById(Long id) {
        Users user = userFeignClient.detail(id).getBody();
        if (user == null) {
            return Optional.empty();
        }

        return Optional.of(
                new Clients(
                        user,
                        random.nextInt(10),
                        generarUsuario(user.nombres(), user.apellidos()),
                        generarContrasenia(8)
                )
        );
    }

    // 🔹 Generar usuario concatenando nombres y apellidos
    private String generarUsuario(String nombres, String apellidos) {
        if (nombres == null || apellidos == null) return null;

        String nombreLimpio = limpiarTexto(nombres);
        String apellidoLimpio = limpiarTexto(apellidos);

        return nombreLimpio + "." + apellidoLimpio;
    }

    // 🔹 Generar contraseña aleatoria de letras y números
    private String generarContrasenia(int longitud) {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < longitud; i++) {
            sb.append(caracteres.charAt(random.nextInt(caracteres.length())));
        }
        return sb.toString();
    }

    // 🔹 Método auxiliar para limpiar texto (quitar tildes y espacios)
    private String limpiarTexto(String texto) {
        String limpio = texto.toLowerCase();
        limpio = Normalizer.normalize(limpio, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "")
                .replaceAll("\\s+", "");
        return limpio;
    }
}
