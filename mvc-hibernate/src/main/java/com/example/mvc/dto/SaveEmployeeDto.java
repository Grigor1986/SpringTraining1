package com.example.mvc.dto;

import com.example.mvc.model.DepartmentType;
import lombok.*;

import javax.validation.constraints.*;
import java.util.Map;
import java.util.TreeMap;

@Data
public class SaveEmployeeDto {
    private Integer id;
    @NotBlank(message = "Имя должно быть явно задано")
    @Pattern(regexp = "\\w+", message = "Имя должно быть на английском языке")
    private String name;
    @NotBlank(message = "Фамилия должна быть явно задана")
    private String surname;
    private String department;
    @Max(value = 30000, message = "ЗП не должна быть больше 30000")
    @Min(value = 10000, message = "ЗП не должна быть меньше 10000")
    @NotEmpty(message = "ЗП должна быть в цифрах")
    private Integer salary;
    private Map<String, String> departments = new TreeMap<>();

    public SaveEmployeeDto() {
        setDepartments();
    }

    public SaveEmployeeDto(Integer id, String name, String surname, String department, Integer salary) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.department = department;
        this.salary = salary;
        setDepartments();
    }

    private void setDepartments() {
       departments.put(DepartmentType.IT.name(), "Айти Отдел");
       departments.put(DepartmentType.HR.name(), "Эйчар");
       departments.put(DepartmentType.FINANCE.name(), "Экономисты");
       departments.put(DepartmentType.MARKETING.name(), "Маркетологи");
    }
}
