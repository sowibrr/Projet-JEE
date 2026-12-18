package sn.edu.ept.entites;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name = "film_text", catalog = "stock")
public class FilmText {
    @Id
    @Column(name = "film_id")
    private Integer filmId;

    private String title;

    private String description;
}
