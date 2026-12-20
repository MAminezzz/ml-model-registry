package ma.devoir.registry.dto;

import java.time.Instant;
import ma.devoir.registry.domain.Evaluation;

public record EvaluationResponse(String id, String metric, double value, String datasetName, String comment,
                                 UserPreview author, String model, Instant publishDate) {
    public static EvaluationResponse of(Evaluation e) {
        return new EvaluationResponse(e.id, e.metric, e.value, e.datasetName, e.comment,
                UserPreview.of(e.author), e.model.id, e.publishDate);
    }
}