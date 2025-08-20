package com.marciocoelho.desafiocrudclientes.dto;

import java.time.Instant;

public class DetailedError extends CustomError {

    private String detail;

    public DetailedError(Instant timestamp, Integer status, String error, String path,String detail) {
        super(timestamp, status, error, path);
        this.detail = detail;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }
}