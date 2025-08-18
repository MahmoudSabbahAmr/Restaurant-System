package com.spring.restaurentt.Configration;

import com.spring.restaurentt.Configration.BundleConfig.BundleTranslatorService;
import com.spring.restaurentt.Exception.IdNotNullException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class ExceptionHandlerConfig {



    @ExceptionHandler(IdNotNullException.class)
    public ResponseEntity<ExceptionResponse> handelSystemException(IdNotNullException exception) {
 BundleMessage  bundleMessage=BundleTranslatorService.getBundleMessageInEnglishAndArabic(exception.getMessage());
        return ResponseEntity
                .badRequest()
                .body(new ExceptionResponse(List.of(bundleMessage), HttpStatus.BAD_REQUEST));



    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {
        List<BundleMessage> messages = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(error -> {
                    String key = error.getDefaultMessage();
                    return BundleTranslatorService.getBundleMessageInEnglishAndArabic(key);
                })
                .collect(Collectors.toList());
        ExceptionResponse response = new ExceptionResponse(
                messages,
                HttpStatus.BAD_REQUEST
        );
        return ResponseEntity.badRequest().body(response);
    }




}


