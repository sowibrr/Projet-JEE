package sn.edu.ept.git.GestionBoutiques.entites;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "film", catalog = "gestion_stock")
@DiscriminatorValue("FILM")
public class Film extends Produit {
    private Integer anneeSortie;

    private Integer duree;

    private String langue;

    @ManyToMany
    @JoinTable(name = "film_acteur", catalog = "gestion_stock",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "acteur_id"))
    private List<Acteur> acteurs;
}
