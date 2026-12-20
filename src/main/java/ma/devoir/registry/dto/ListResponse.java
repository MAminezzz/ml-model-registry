package ma.devoir.registry.dto;

import java.util.List;
import java.util.function.Function;
import org.springframework.data.domain.Page;

/** Le format "List" du sujet. page commence à 1. */
public record ListResponse<T>(List<T> data, long total, int page, int limit) {
    public static <E, T> ListResponse<T> of(Page<E> p, Function<E, T> mapper) {
        return new ListResponse<>(p.getContent().stream().map(mapper).toList(),
                p.getTotalElements(), p.getNumber() + 1, p.getSize());
    }
}