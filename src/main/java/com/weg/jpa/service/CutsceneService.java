package com.weg.jpa.service;

import com.weg.jpa.exceptions.AlreadyExists;
import com.weg.jpa.model.Cutscene;
import com.weg.jpa.repository.CutsceneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CutsceneService {
    private final CutsceneRepository repository;

    public Cutscene addCut (Cutscene cut) throws AlreadyExists{
        if(repository.existsById(cut.getId())){
            throw new AlreadyExists("Cutscene already exists");
        }
        return repository.save(cut);
    }
    public List<Cutscene> getAllCut(){
        return repository.findAll();
    }
    public Cutscene getCutById(Long id) throws AlreadyExists{
        return repository.findById(id).orElseThrow(() -> new AlreadyExists("Cutscene doesn't exists"));
    }

    public Cutscene updCutscene (Long id, Cutscene cut) throws AlreadyExists{
        Cutscene foundCut = getCutById(id);

        foundCut.setCharacters(cut.getCharacters());
        foundCut.setId(cut.getId());
        foundCut.setDuration(cut.getDuration());

        return repository.save(cut);
    }

    public void dltCut (Long id){
       repository.deleteById(id);
    }
}
