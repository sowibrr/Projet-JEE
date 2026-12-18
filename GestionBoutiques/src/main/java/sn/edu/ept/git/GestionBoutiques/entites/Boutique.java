package sn.edu.ept.git.GestionBoutiques.entites;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "boutique", catalog = "gestion_boutique")
public class Boutique {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String nom;

    private String activite;

    private String telephone;

    private Boolean ouverte;

    @Embedded
    private Adresse adresse;

    @OneToMany(mappedBy = "boutique")
    private List<Affectation> affectations;

    @OneToMany(mappedBy = "boutique")
    private List<Stock> stocks;
}
