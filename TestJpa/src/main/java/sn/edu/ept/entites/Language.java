package sn.edu.ept.entites;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "language", catalog = "stock")
public class Language {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "language_id")
    private Integer languageId;

    private String name;

    @Column(name = "last_update")
    private LocalDateTime lastUpdate;

    @OneToMany(cascade=CascadeType.ALL, mappedBy = "language")
    private List<Film> films;

    @OneToMany(cascade=CascadeType.ALL, mappedBy = "originalLanguage")
    private List<Film> originalFilms;
}
