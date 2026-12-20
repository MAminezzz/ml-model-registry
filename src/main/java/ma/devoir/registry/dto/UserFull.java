package ma.devoir.registry.dto;

import java.time.Instant;
import java.time.LocalDate;
import ma.devoir.registry.domain.Location;
import ma.devoir.registry.domain.User;

public record UserFull(String id, String title, String firstName, String lastName, String email,
                       String organization, LocalDate dateOfBirth, Instant registerDate, String phone,
                       String picture, Location location) {
    public static UserFull of(User u) {
        return new UserFull(u.id, u.title, u.firstName, u.lastName, u.email, u.organization,
                u.dateOfBirth, u.registerDate, u.phone, u.picture, u.location);
    }
}