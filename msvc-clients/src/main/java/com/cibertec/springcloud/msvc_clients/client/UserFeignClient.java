package com.cibertec.springcloud.msvc_clients.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.cibertec.springcloud.msvc_clients.model.Users;
import java.util.List;

@FeignClient(url = "http://localhost:8001/api/user", name = "msvc-users")
public interface UserFeignClient {

    @GetMapping
    ResponseEntity<List<Users>> list();

    @GetMapping("/{id}")
    ResponseEntity<Users> detail(@PathVariable Long id);
}
