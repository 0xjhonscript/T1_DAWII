package com.cibertec.springcloud.msvc_clients.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cibertec.springcloud.msvc_clients.model.Clients;
import com.cibertec.springcloud.msvc_clients.service.ClientsService;

@RestController
@RequestMapping("/api/clients")
public class ClientsController {

    @Autowired
    private ClientsService clientsService;

    @GetMapping
    public ResponseEntity <List<Clients>> list(){
        return ResponseEntity.ok(clientsService.findALL());

    }

    @GetMapping("/{id}")
    public ResponseEntity<Clients> detail(@PathVariable Long id){
        Optional <Clients> optional = clientsService.findById(id);
        if(optional.isPresent()){
            return ResponseEntity.ok(optional.get());
            
        } else {
            return ResponseEntity.notFound().build();
        }

}
}
