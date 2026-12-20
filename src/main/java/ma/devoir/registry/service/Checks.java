package ma.devoir.registry.service;

import java.util.regex.Pattern;
import ma.devoir.registry.error.ApiException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/** Vérifications communes des paramètres d'URL. */
final class Checks {
    private static final Pattern UUID_FORMAT =
            Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

    static String id(String id) {
        if (!UUID_FORMAT.matcher(id).matches()) {
            throw ApiException.badParam("id invalide : un UUID est attendu");
        }
        return id;
    }

    /** Les plus récents en premier. */
    static Pageable page(int page, int limit, String dateField) {
        check(page, limit);
        return PageRequest.of(page - 1, limit, Sort.by(Sort.Direction.DESC, dateField));
    }

    static Pageable page(int page, int limit) {
        check(page, limit);
        return PageRequest.of(page - 1, limit);
    }

    private static void check(int page, int limit) {
        if (page < 1 || limit < 1 || limit > 50) {
            throw ApiException.badParam("page >= 1 et limit entre 1 et 50");
        }
    }
}