package sn.edu.ept.git.GestionBoutiques.entites;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class Adresse {
    private String rue;

    private String ville;

    private String codePostal;

    private String pays;
}
