package com.crud.crudOperations.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
public class StudentDto {

    public static Class<? extends StudentDto> java;
    private long id;
    @Setter
    private String name;
    @Setter
    private String email;

    public StudentDto(long id, String name, String email){
        this.id=id;
        this.name=name;
        this.email=email;
    }

    public void setId(int id) { this.id = id; }

}
