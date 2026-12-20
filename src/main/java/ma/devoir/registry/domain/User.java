package ma.devoir.registry.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/** Table des utilisateurs ("user" est un mot réservé en SQL, d'où app_user). */
@Entity
@Table(name = "app_user")
public class User {
    @Id
    public String id = UUID.randomUUID().toString();
    public String title;
    public String firstName;
    public String lastName;
    @Column(unique = true)
    public String email;
    public String organization;
    public LocalDate dateOfBirth;
    public Instant registerDate = Instant.now();
    public String phone;
    public String picture;
    @Embedded
    public Location location;
}