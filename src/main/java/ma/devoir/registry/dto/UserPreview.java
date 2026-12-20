package ma.devoir.registry.dto;

import ma.devoir.registry.domain.User;

public record UserPreview(String id, String title, String firstName, String lastName, String picture) {
    public static UserPreview of(User u) {
        return new UserPreview(u.id, u.title, u.firstName, u.lastName, u.picture);
    }
}