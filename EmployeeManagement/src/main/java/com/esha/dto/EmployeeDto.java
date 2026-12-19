package com.esha.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {//to transfer the data b/w clinet and server(used to send receive data from api)


    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
