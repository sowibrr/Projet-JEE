package sn.edu.ept.entites;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "film_actor", catalog = "stock")
public class FilmActor {
    @EmbeddedId
    private FilmActorId id;

    @ManyToOne
    @JoinColumn(name = "actor_id", insertable = false, updatable = false)
    private Actor actor;

    @ManyToOne
    @JoinColumn(name = "film_id", insertable = false, updatable = false)
    private Film film;

    @Column(name = "last_update")
    private LocalDateTime lastUpdate;
}
