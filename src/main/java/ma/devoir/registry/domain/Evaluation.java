package ma.devoir.registry.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
public class Evaluation {
    @Id
    public String id = UUID.randomUUID().toString();
    public String metric;
    @Column(name = "metric_value")
    public double value;
    public String datasetName;
    @Column(length = 500)
    public String comment;
    public Instant publishDate = Instant.now();

    @ManyToOne(optional = false)
    public User author;

    @ManyToOne(optional = false)
    public MlModel model;
}