package com.weg.jpa.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "npc")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class NPC {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String type;
    @Column(nullable = false, name = "max_life")
    private Double maxLife;
    @Column(nullable = false, name = "attack_strength")
    private Double attackStrength;
    @Column(nullable = false)
    private String ai;
}
