package ma.devoir.registry.dto;

import java.time.Instant;
import java.util.List;
import ma.devoir.registry.domain.MlModel;

public record ModelPreview(String id, String name, String description, String framework, String version,
                           long downloads, List<String> tags, Instant publishDate, UserPreview owner) {
    public static ModelPreview of(MlModel m) {
        String d = m.description;
        if (d != null && d.length() > 50) {
            d = d.substring(0, 50); // aperçu
        }
        return new ModelPreview(m.id, m.name, d, m.framework, m.modelVersion, m.downloads,
                List.copyOf(m.tags), m.publishDate, UserPreview.of(m.owner));
    }
}