package ma.devoir.registry.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

public record EvaluationRequest(
        @NotNull @Pattern(regexp = "^(accuracy|f1|auc|rmse|mae)$") String metric,
        @NotNull @PositiveOrZero Double value,
        @Size(min = 2, max = 100) String datasetName,
        @Size(min = 2, max = 500) String comment,
        @NotBlank String author,
        @NotBlank String model) {

    @JsonIgnore
    @AssertTrue(message = "value doit être entre 0 et 1 pour accuracy, f1 et auc")
    public boolean isValueInRange() {
        if (value == null || metric == null || metric.equals("rmse") || metric.equals("mae")) {
            return true;
        }
        return value <= 1;
    }
}