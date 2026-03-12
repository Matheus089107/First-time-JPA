package com.weg.jpa.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "enviroment")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Enviroment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private List<String> assets;
    @Column(nullable = false)
    private String skybox;
    @Column(nullable = false)
    private String terrain;
    @Column(nullable = false)
    private boolean dayCycle;

}
