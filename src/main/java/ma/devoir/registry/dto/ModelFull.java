package ma.devoir.registry.dto;

import java.time.Instant;
import java.util.List;
import ma.devoir.registry.domain.MlModel;

public record ModelFull(String id, String name, String description, String framework, String version,
                        String artifactUrl, long downloads, List<String> tags, Instant publishDate,
                        UserPreview owner) {
    public static ModelFull of(MlModel m) {
        return new ModelFull(m.id, m.name, m.description, m.framework, m.modelVersion, m.artifactUrl,
                m.downloads, List.copyOf(m.tags), m.publishDate, UserPreview.of(m.owner));
    }
}