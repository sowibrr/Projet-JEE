package sn.edu.ept.entites;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class FilmCategoryId implements Serializable {
    @Column(name = "category_id")
    private Integer categoryId;

    @Column(name = "film_id")
    private Integer filmId;
}
