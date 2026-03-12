package com.weg.jpa.controllers;

import com.weg.jpa.exceptions.AlreadyExists;
import com.weg.jpa.model.NPC;
import com.weg.jpa.service.NPCService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/npc")
public class NPCCotroller {

    private final NPCService service;

    @PostMapping
    public NPC addNpc(NPC npc) throws AlreadyExists{
        return service.addNpc(npc);
    }
    @GetMapping
    public List<NPC> getAllNpc(){
        return service.getAllNcp();
    }
    @GetMapping("/{id}")
    public NPC getNPCById(@PathVariable Long id) throws AlreadyExists{
        return service.getNpcById(id);
    }
    @PutMapping("/{id}")
    public NPC updNpc(@PathVariable Long id, @RequestBody NPC npc) throws AlreadyExists{
        return service.updNpc(id, npc);
    }
    @DeleteMapping("/{id}")
    public void dltNPC(Long id){
        service.dltNPC(id);
    }

}
