package com.weg.jpa.controllers;

import com.weg.jpa.exceptions.AlreadyExists;
import com.weg.jpa.model.UI;
import com.weg.jpa.service.UIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ui")
public class UIController {

    private final UIService service;

    @PostMapping
    public UI addUI(UI ui) throws AlreadyExists {
        return service.addUI(ui);
    }
    @GetMapping
    public List<UI> getUIs(){
        return service.getAllUi();
    }
    @GetMapping("/{id}")
    public UI getUIById(@PathVariable Long id) throws AlreadyExists {
        return service.getUiById(id);
    }
    @PutMapping("/{id}")
    public UI updUi (@PathVariable Long id, @RequestBody UI ui) throws AlreadyExists {
        return service.updUI(id, ui);
    }
    @DeleteMapping("/{id}")
    public void dltUI(@PathVariable Long id) throws AlreadyExists {
        service.dltUI(id);
    }
}
