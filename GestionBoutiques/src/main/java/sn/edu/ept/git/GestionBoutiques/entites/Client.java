package sn.edu.ept.git.GestionBoutiques.entites;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "client", catalog = "gestion_personne")
@DiscriminatorValue("CLIENT")
public class Client extends Personne {
    private LocalDate dateInscription;

    @OneToMany(mappedBy = "client")
    private List<Vente> ventes;

    @OneToMany(mappedBy = "client")
    private List<Location> locations;
}
