package com.weg.jpa.service;

import com.weg.jpa.exceptions.AlreadyExists;
import com.weg.jpa.model.Enviroment;
import com.weg.jpa.repository.EnviromentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.couchbase.CouchbaseProperties;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnviromentService {
    private final EnviromentRepository repository;

    public Enviroment addEnviroment(Enviroment enviroment) throws AlreadyExists{
        if(repository.existsById(enviroment.getId())){
            throw new AlreadyExists("Map doesn't exists");
        }
        return repository.save(enviroment);
    }

    public List<Enviroment> getAllEnviroment(){
        return repository.findAll();
    }
    public Enviroment getEnviromentById(Long id) throws AlreadyExists{
        return repository.findById(id).orElseThrow(() -> new AlreadyExists("Map doesn't exists"));
    }

    public Enviroment updEnviroment(Long id, Enviroment env) throws AlreadyExists{
        Enviroment foundEnv = getEnviromentById(id);

        foundEnv.setId(env.getId());
        foundEnv.setTerrain(env.getTerrain());
        foundEnv.setSkybox(env.getSkybox());
        foundEnv.setAssets(env.getAssets());
        foundEnv.setDayCycle(env.isDayCycle());

        return repository.save(foundEnv);
    }
    public void dltEnviroment(Long id){
        repository.deleteById(id);
    }
}
