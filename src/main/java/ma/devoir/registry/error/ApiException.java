package ma.devoir.registry.error;

import org.springframework.http.HttpStatus;

/** Exception métier : elle porte le statut HTTP et le code d'erreur du sujet. */
public class ApiException extends RuntimeException {
    public final HttpStatus status;
    public final String code;

    public ApiException(HttpStatus status, String code, String message) {
        super(message);
        this.status = status;
        this.code = code;
    }

    public static ApiException badParam(String message) {
        return new ApiException(HttpStatus.BAD_REQUEST, "PARAMS_NOT_VALID", message);
    }

    public static ApiException badBody(String message) {
        return new ApiException(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID", message);
    }

    public static ApiException notFound(String message) {
        return new ApiException(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", message);
    }
}