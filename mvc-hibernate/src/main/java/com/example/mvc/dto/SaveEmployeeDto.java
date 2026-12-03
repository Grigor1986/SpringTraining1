package com.example.mvc.dto;

import lombok.*;

import javax.validation.constraints.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SaveEmployeeDto {
    private Integer id;
    @NotBlank(message = "Имя должно быть явно задано")
    @Pattern(regexp = "\\w+", message = "Имя должно быть на английском языке")
    private String name;
    @NotBlank(message = "Фамилия должна быть явно задана")
    private String surname;
    @NotBlank(message = "Отдел должен быть явно задан")
    private String department;
    @Max(value = 30000, message = "ЗП не должна быть больше 30000")
    @Min(value = 10000, message = "ЗП не должна быть меньше 10000")
    @NotEmpty(message = "ЗП должна быть в цифрах")
    private Integer salary;
}
