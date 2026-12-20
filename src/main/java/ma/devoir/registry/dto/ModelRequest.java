package ma.devoir.registry.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public record ModelRequest(
        @NotBlank @Size(min = 3, max = 50) String name,
        @Size(min = 6, max = 1000) String description,
        @NotNull @Pattern(regexp = "^(pytorch|tensorflow|sklearn|xgboost|other)$") String framework,
        @NotNull @Pattern(regexp = "^\\d+\\.\\d+\\.\\d+$") String version,
        @Size(min = 6, max = 200) @Pattern(regexp = "^https?://\\S+$") String artifactUrl,
        @PositiveOrZero Long downloads,
        List<@NotNull @Pattern(regexp = "^[A-Za-z0-9_-]{1,30}$") String> tags,
        @NotBlank String owner) {
}