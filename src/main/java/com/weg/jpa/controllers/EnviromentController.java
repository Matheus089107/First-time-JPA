package com.weg.jpa.controllers;

import com.weg.jpa.exceptions.AlreadyExists;
import com.weg.jpa.model.Enviroment;
import com.weg.jpa.service.EnviromentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnviromentController {
    private final EnviromentService service;

    @PostMapping
    public Enviroment addEnv(Enviroment env) throws AlreadyExists{
        return service.addEnviroment(env);
    }

    @GetMapping
    public List<Enviroment> getAllEnv (){
        return service.getAllEnviroment();
    }

    @GetMapping("/{id}")
    public Enviroment GetEnvById(@PathVariable Long id) throws AlreadyExists{
        return service.getEnviromentById(id);
    }

    @PutMapping("/{id}")
    public Enviroment updEnv(Long id, Enviroment env) throws AlreadyExists{
        return service.updEnviroment(id, env);
    }
    @DeleteMapping("/{id}")
    public void dltEnv(Long id) throws AlreadyExists{
        service.dltEnviroment(id);
    }
}
