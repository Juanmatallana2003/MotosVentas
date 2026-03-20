package com.products.backend.exception;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleNotFound(ResourceNotFoundException ex){
        return ResponseEntity.status(404).body(Map.of("status",404,"mensaje",ex.getMessage()));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleValidation(MethodArgumentNotValidException ex){
        Map<String,String> errores = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(e->errores.put(((FieldError)e).getField(),e.getDefaultMessage()));
        return ResponseEntity.status(400).body(Map.of("status",400,"mensaje","Error de validación","errores",errores));
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> handleIllegal(IllegalArgumentException ex){
        return ResponseEntity.status(400).body(Map.of("status",400,"mensaje",ex.getMessage()));
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handleGeneral(Exception ex){
        return ResponseEntity.status(500).body(Map.of("status",500,"mensaje","Error: "+ex.getMessage()));
    }
}