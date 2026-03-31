package com.kej.college.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BulkResponse {

    private int total;
    private int valid;
    private int invalid;
    private List<String> errors;
}