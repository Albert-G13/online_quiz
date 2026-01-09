package kg.attractor.online_quiz_platform.exceptions;

import jakarta.validation.ConstraintViolationException;
import kg.attractor.online_quiz_platform.model.CustomErrorResponse;
import kg.attractor.online_quiz_platform.service.impl.ErrorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalControllerAdvice {
    private final ErrorService errorService;

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<CustomErrorResponse> noSuchElementHandler(NoSuchElementException e){
        return new ResponseEntity<>( errorService.makeResponse(e), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomErrorResponse> validationHandler(MethodArgumentNotValidException e){
        return new ResponseEntity<> (errorService.makeResponse(e.getBindingResult()), HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<CustomErrorResponse> constraintViolationHandler(
            ConstraintViolationException e
    ) {
        Map<String, List<String>> reasons = new HashMap<>();

        e.getConstraintViolations().forEach(v -> {
            String field = v.getPropertyPath().toString();
            reasons.put(field, List.of(v.getMessage()));
        });

        CustomErrorResponse response = new CustomErrorResponse();
        response.setError("Validation Error");
        response.setReasons(reasons);

        return ResponseEntity.badRequest().body(response);
    }
}
