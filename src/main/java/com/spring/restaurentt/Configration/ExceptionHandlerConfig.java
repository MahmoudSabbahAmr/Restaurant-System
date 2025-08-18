package com.spring.restaurentt.Configration;
import com.spring.restaurentt.Configration.Bundle.BundleTranslationService;
import com.spring.restaurentt.Exception.SystemException;
import com.spring.restaurentt.controller.vm.ExceptionVm.BundleMessage;
import com.spring.restaurentt.controller.vm.ExceptionVm.ExceptionResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class ExceptionHandlerConfig {

    @ExceptionHandler(SystemException.class)
    public ResponseEntity<ExceptionResponse> handleSystemException(SystemException exception) {
        // message to bundlemessage
        BundleMessage bundleMessage = BundleTranslationService.getBundleMessageInEnglishAndArabic(exception.getMessage());

        // to list
        List<BundleMessage> messages = List.of(bundleMessage);

        // final reponse
        return ResponseEntity
                .status(exception.getStatus())
                .body(new ExceptionResponse(messages, exception.getStatus()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> handleValidationException(MethodArgumentNotValidException ex) {
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
        //message to bundlemessage ar and en
        List<BundleMessage> errors = fieldErrors.stream()
                .map(fieldError -> BundleTranslationService.getBundleMessageInEnglishAndArabic(fieldError.getDefaultMessage()))
                .collect(Collectors.toList());

        ExceptionResponse response = new ExceptionResponse(errors, HttpStatus.BAD_REQUEST);
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ExceptionResponse> handleConstraintViolationException(ConstraintViolationException ex) {
        List<BundleMessage> errors = ex.getConstraintViolations()
                .stream()
                .map(violation -> {
                    String messageKey = violation.getMessage();
                    return BundleTranslationService.getBundleMessageInEnglishAndArabic(messageKey);
                })
                .collect(Collectors.toList());

        ExceptionResponse response = new ExceptionResponse(errors, HttpStatus.BAD_REQUEST);
        return ResponseEntity.badRequest().body(response);
    }
}


