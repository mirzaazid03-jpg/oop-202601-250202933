package id.ac.upb.asetpinjam.api.error;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import id.ac.upb.asetpinjam.api.aset.AsetSudahAdaException;
import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;

/**
 * Minggu 12-13: satu tempat memetakan exception ke respons HTTP berbentuk KesalahanApi.
 *
 * <p>Pemetaan yang diuji:
 * AsetTidakDitemukanException -> 404; AsetSudahAdaException -> 409;
 * MethodArgumentNotValidException (validasi @Valid) -> 400 dengan "kesalahan" berisi pesan per field;
 * IllegalArgumentException (mis. dari AsetFactory) -> 400.
 *
 * <p>TODO: tambahkan metode @ExceptionHandler untuk masing-masing.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AsetTidakDitemukanException.class)
    public ResponseEntity<KesalahanApi> tanganiTidakDitemukan(
            AsetTidakDitemukanException e) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new KesalahanApi(
                404,
                e.getMessage(),
                Map.of()
            ));
    }

    @ExceptionHandler(AsetSudahAdaException.class)
    public ResponseEntity<KesalahanApi> tanganiSudahAda(
            AsetSudahAdaException e) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(new KesalahanApi(
                409,
                e.getMessage(),
                Map.of()
            ));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<KesalahanApi> tanganiArgumen(
            IllegalArgumentException e) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(new KesalahanApi(
                400,
                e.getMessage(),
                Map.of()
            ));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<KesalahanApi> tanganiValidasi(
            MethodArgumentNotValidException e) {

        Map<String, String> kesalahan = new LinkedHashMap<>();

        for (FieldError error : e.getBindingResult().getFieldErrors()) {
            kesalahan.putIfAbsent(
                error.getField(),
                error.getDefaultMessage()
            );
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(new KesalahanApi(
                400,
                "Validasi gagal",
                kesalahan
            ));
    }
}