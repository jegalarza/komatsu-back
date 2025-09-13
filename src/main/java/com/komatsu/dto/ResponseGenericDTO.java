package com.komatsu.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseGenericDTO {

    private boolean success;
    private String message;
    private Object data;
    private HttpStatus status;

    public ResponseGenericDTO(boolean success, String message, Object data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public ResponseGenericDTO(Object data, boolean success, String message, HttpStatus status) {
        this.data = data;
        this.success = success;
        this.message = message;
        this.status = status;
    }

}
