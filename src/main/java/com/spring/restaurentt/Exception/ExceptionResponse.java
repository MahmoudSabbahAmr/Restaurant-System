package com.spring.restaurentt.Exception;

import com.spring.restaurentt.Configration.BundleConfig.BundleMessage;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;


@Getter
@Setter
public class ExceptionResponse {

    private List<BundleMessage> message;
    private HttpStatus status;
    private LocalDate localDate;


    public ExceptionResponse(List<BundleMessage> message, HttpStatus status) {
        this.message = message;
        this.localDate = LocalDate.now();
        this.status = status;

    }
}
