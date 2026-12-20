package ma.devoir.registry.domain;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Adresse : stockée dans les colonnes de la table app_user. */
@Embeddable
public class Location {
    @Size(min = 5, max = 100)
    public String street;
    @Size(min = 2, max = 30)
    public String city;
    @Size(min = 2, max = 30)
    public String state;
    @Size(min = 2, max = 30)
    public String country;
    /** De -12:00 à +14:00, ex. +7:00 ou -1:00 */
    @Pattern(regexp = "^(\\+(0?\\d|1[0-4])|-(0?\\d|1[0-2])):[0-5]\\d$")
    public String timezone;
}