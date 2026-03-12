package com.weg.jpa.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Struct;
import java.util.List;

@Entity
@Table(name = "ui")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UI {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String text;

    @Column(nullable = false)
    private String buttons;

    @Column(nullable = false, name = "progress_bar")
    private Double progressBar;

    @Column(nullable = false)
    private List<String> Objects;

}
