package dev.hemk.springbootessentials.exception;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorResponse {

    //  substituída por ProblemDetail no GlobalExceptionHandler
    private String message;
    private Integer status;
}
