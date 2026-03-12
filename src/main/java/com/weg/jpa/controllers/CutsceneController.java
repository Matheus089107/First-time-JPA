package com.weg.jpa.controllers;

import com.weg.jpa.exceptions.AlreadyExists;
import com.weg.jpa.model.Cutscene;
import com.weg.jpa.service.CutsceneService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CutsceneController {
    private final CutsceneService service;

    @PostMapping
    public Cutscene addCut(Cutscene cut) throws AlreadyExists{
        return service.addCut(cut);
    }
    @GetMapping
    public List<Cutscene> getAllCut(){
        return service.getAllCut();
    }
    @GetMapping("/{id}")
    public Cutscene getCutById(Long id) throws AlreadyExists{
        return service.getCutById(id);
    }
    @PutMapping("/{id}")
    public Cutscene updCut(Long id, Cutscene cut) throws AlreadyExists{
        return service.updCutscene(id, cut);
    }
    @DeleteMapping("/{id}")
    public void dltCut(Long id){
        service.dltCut(id);
    }
}
