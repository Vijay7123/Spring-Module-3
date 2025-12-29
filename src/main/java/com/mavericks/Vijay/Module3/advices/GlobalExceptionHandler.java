package com.mavericks.Vijay.Module3.advices;

import com.mavericks.Vijay.Module3.exceptions.ProductResourceNotFound;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> internalServerError(Exception ex){
        ApiError error = ApiError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(ex.getMessage())
                .exception(ex.getClass().getSimpleName())
                .build();
        return buildResponse(error);

    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleInputValidations(MethodArgumentNotValidException ex){
        List<String> errors = ex.getBindingResult()
                .getAllErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

        ApiError error = ApiError.builder()
                .status(HttpStatus.BAD_REQUEST)
                .message("Invalid Parameters.")
                .exception(ex.getClass().getSimpleName())
                .subErrors(errors)
                .build();

        return buildResponse(error);
    }

    @ExceptionHandler(ProductResourceNotFound.class)
    public ResponseEntity<ApiResponse<?>> productNotFoundException(Exception e){
        ApiError error = ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .message(e.getMessage())
                .exception(e.getClass().getSimpleName())
                .build();
        return buildResponse(error);
    }

    private ResponseEntity<ApiResponse<?>>buildResponse(ApiError error){
        return new ResponseEntity<>(new ApiResponse<>(error),error.getStatus());
    }
}
