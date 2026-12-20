package ma.devoir.registry.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import ma.devoir.registry.domain.Location;

/** Ce que le client a le droit d'envoyer (ni id ni registerDate). */
public record UserRequest(
        @Pattern(regexp = "^(mr|miss|dr|)$") String title,
        @NotBlank @Size(min = 2, max = 50) String firstName,
        @NotBlank @Size(min = 2, max = 50) String lastName,
        @NotBlank @Email String email,
        @Size(min = 2, max = 100) String organization,
        LocalDate dateOfBirth,
        String phone,
        @Pattern(regexp = "^https?://\\S+$") String picture,
        @Valid Location location) {

    @JsonIgnore
    @AssertTrue(message = "dateOfBirth doit être entre 1900-01-01 et aujourd'hui")
    public boolean isDateOfBirthInRange() {
        return dateOfBirth == null
                || (!dateOfBirth.isBefore(LocalDate.of(1900, 1, 1)) && !dateOfBirth.isAfter(LocalDate.now()));
    }
}