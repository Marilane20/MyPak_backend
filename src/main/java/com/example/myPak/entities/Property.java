package com.example.myPak.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "property")

public class Property {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String description;
    private Double prix;
    private String ville;
    private String quartier;
    private boolean isAvailable = true;

    @ManyToOne
    @JoinColumn(name = "user_id") // Crée une colonne user_id pour la clé étrangère
    private User user;

    @OneToMany(mappedBy = "property", cascade = CascadeType.ALL)
    private List<Photo> photos;
}
