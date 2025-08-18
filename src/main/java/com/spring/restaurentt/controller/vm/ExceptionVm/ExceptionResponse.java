package com.spring.restaurentt.controller.vm.ExceptionVm;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;


@Getter
@Setter
public class ExceptionResponse {

    private List<com.spring.restaurentt.controller.vm.ExceptionVm.BundleMessage> message;
    private HttpStatus status;
    private LocalDate localDate;


    public ExceptionResponse(List<BundleMessage> message, HttpStatus status) {
        this.message = message;
        this.localDate = LocalDate.now();
        this.status = status;

    }
}
