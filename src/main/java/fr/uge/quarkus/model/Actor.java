package fr.uge.quarkus.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "actor")
public class Actor extends PanacheEntityBase {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "actor_id", columnDefinition = "smallint UNSIGNED not null")
  public Short id;

  @Column(name = "first_name", nullable = false, length = 45)
  public String firstName;

  @Column(name = "last_name", nullable = false, length = 45)
  public String lastName;

  @CreationTimestamp
  @Column(name = "last_update", nullable = false)
  public Instant lastUpdate;

}
