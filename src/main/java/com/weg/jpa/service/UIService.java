package com.weg.jpa.service;

import com.weg.jpa.exceptions.AlreadyExists;
import com.weg.jpa.model.UI;
import com.weg.jpa.repository.UIRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UIService {
    private final UIRepository repository;

    public UI addUI (UI ui) throws AlreadyExists {
        if (repository.existsById(ui.getId())) {
            throw new AlreadyExists("Player already exists");
        }
        return repository.save(ui);
    }

    public List<UI> getAllUi(){
        return repository.findAll();
    }

    public UI getUiById(Long id) throws AlreadyExists {
        return repository.findById(id).orElseThrow(() -> new AlreadyExists("Player doesn't exists"));
    }

    public UI updUI(Long id, UI ui) throws AlreadyExists {
        UI foundUI = getUiById(id);

        foundUI.setButtons(ui.getButtons());
        foundUI.setText(ui.getText());
        foundUI.setObjects(ui.getObjects());
        foundUI.setProgressBar(ui.getProgressBar());

        return repository.save(foundUI);
    }
    public void dltUI(Long id){
        repository.deleteById(id);
    }
}

