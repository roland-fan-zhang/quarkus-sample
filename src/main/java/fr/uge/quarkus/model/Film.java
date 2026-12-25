package fr.uge.quarkus.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "film")
public class Film extends PanacheEntityBase {

  public static final byte DEFAULT_RENTAL_DURATION = 3;
  public static final BigDecimal DEFAULT_RENTAL_RATE = new BigDecimal("4.99");
  public static final BigDecimal DEFAULT_REPLACEMENT_COST = new BigDecimal("19.99");
  public static final String DEFAULT_RATING = "G";

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "film_id", columnDefinition = "smallint UNSIGNED not null")
  public Short id;

  @Column(name = "title", nullable = false, length = 128)
  public String title;

  @Column(name = "description", columnDefinition = "tinytext")
  public String description;

  @Column(name = "release_year", columnDefinition = "year")
  public Short releaseYear;

  @Column(name = "language_id", columnDefinition = "tinyint UNSIGNED not null")
  public Byte languageId;

  @ColumnDefault("'3'")
  @Column(name = "rental_duration", columnDefinition = "tinyint UNSIGNED not null")
  public Byte rentalDuration;

  @ColumnDefault("4.99")
  @Column(name = "rental_rate", nullable = false, precision = 4, scale = 2)
  public BigDecimal rentalRate;

  @Column(name = "length", columnDefinition = "smallint UNSIGNED")
  public Short length;

  @ColumnDefault("19.99")
  @Column(name = "replacement_cost", nullable = false, precision = 5, scale = 2)
  public BigDecimal replacementCost;

  @ColumnDefault("'G'")
  @Column(name = "rating", columnDefinition = "tinytext default 'G'")
  public String rating;

  @Column(name = "special_features", columnDefinition = "tinytext")
  public String specialFeatures;

  @CreationTimestamp
  @Column(name = "last_update", nullable = false)
  public Instant lastUpdate;

}
