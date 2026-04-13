package com.StudentCrud.StudentCrud.dto;

import com.StudentCrud.StudentCrud.Entity.Student;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class StdResponseStructure<T> {

    private int statusCode;
    private String message;
    private T data;
}
