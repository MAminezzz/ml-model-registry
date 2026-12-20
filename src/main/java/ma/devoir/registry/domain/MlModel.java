package ma.devoir.registry.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

/** Un modèle de Machine Learning (nommé MlModel pour éviter la confusion avec d'autres "Model"). */
@Entity
@Table(name = "ml_model")
public class MlModel {
    @Id
    public String id = UUID.randomUUID().toString();
    public String name;
    @Column(length = 1000)
    public String description;
    public String framework;
    public String modelVersion;
    public String artifactUrl;
    public long downloads;
    public Instant publishDate = Instant.now();

    /** Plusieurs modèles appartiennent à un utilisateur. */
    @ManyToOne(optional = false)
    public User owner;

    @ElementCollection
    @CollectionTable(name = "model_tag")
    @Column(name = "tag")
    public Set<String> tags = new LinkedHashSet<>();
}