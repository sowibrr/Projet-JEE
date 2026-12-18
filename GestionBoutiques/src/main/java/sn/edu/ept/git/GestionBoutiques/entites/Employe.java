package sn.edu.ept.git.GestionBoutiques.entites;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "employe", catalog = "gestion_personne")
@DiscriminatorValue("EMPLOYE")
public class Employe extends Personne {
    @Column(nullable = false, unique = true)
    private String login;

    @Column(nullable = false)
    private String motDePasse;

    private Boolean actif;

    @OneToMany(mappedBy = "employe")
    private List<Affectation> affectations;
}
