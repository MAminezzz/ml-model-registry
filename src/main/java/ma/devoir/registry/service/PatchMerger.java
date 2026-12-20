package ma.devoir.registry.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.validation.Validator;
import java.util.stream.Collectors;
import ma.devoir.registry.error.ApiException;
import org.springframework.stereotype.Component;

/**
 * PATCH : on part des valeurs actuelles, on écrase avec les champs reçus,
 * puis on valide le résultat avec les mêmes règles qu'à la création.
 */
@Component
public class PatchMerger {
    private final ObjectMapper mapper;
    private final Validator validator;

    public PatchMerger(ObjectMapper mapper, Validator validator) {
        this.mapper = mapper;
        this.validator = validator;
    }

    public <T> T merge(T current, JsonNode patch, Class<T> type, String forbiddenField) {
        if (!patch.isObject()) {
            throw ApiException.badBody("Un objet JSON est attendu");
        }
        if (patch.has(forbiddenField)) {
            throw ApiException.badBody("La modification de " + forbiddenField + " est interdite");
        }
        ObjectNode merged = mapper.valueToTree(current);
        merged.setAll((ObjectNode) patch);
        T result;
        try {
            result = mapper.treeToValue(merged, type);
        } catch (JsonProcessingException | IllegalArgumentException e) {
            throw ApiException.badBody("Clé inconnue ou mauvais type");
        }
        var violations = validator.validate(result);
        if (!violations.isEmpty()) {
            throw ApiException.badBody(violations.stream()
                    .map(v -> v.getPropertyPath() + " : " + v.getMessage())
                    .collect(Collectors.joining(", ")));
        }
        return result;
    }
}