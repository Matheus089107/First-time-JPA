package com.weg.jpa.service;

import com.weg.jpa.controllers.NPCCotroller;
import com.weg.jpa.exceptions.AlreadyExists;
import com.weg.jpa.model.NPC;
import com.weg.jpa.repository.NPCRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NPCService {
    private final NPCRepository repository;

    public NPC addNpc(NPC npc) throws AlreadyExists {
        if(repository.existsById(npc.getId())){
            throw new AlreadyExists("NPC doesn't exists");
        }
        return repository.save(npc);
    }
    public List<NPC> getAllNcp(){
        return repository.findAll();
    }
    public NPC getNpcById(Long id) throws AlreadyExists{
        return repository.findById(id).orElseThrow(() -> new AlreadyExists("NPC doesn't exists"));
    }

    public NPC updNpc(Long id, NPC npc) throws AlreadyExists{
        NPC foundNPC = getNpcById(id);

        foundNPC.setAi(npc.getAi());
        foundNPC.setId(npc.getId());
        foundNPC.setType(npc.getType());
        foundNPC.setMaxLife(npc.getMaxLife());
        foundNPC.setAttackStrength(npc.getAttackStrength());

        return repository.save(foundNPC);
    }
    public void dltNPC(Long id){
        repository.deleteById(id);
    }
}
