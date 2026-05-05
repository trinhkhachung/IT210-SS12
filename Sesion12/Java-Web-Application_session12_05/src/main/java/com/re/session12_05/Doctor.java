package com.re.session12_05;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {
    private String id;
    private String name;
    private String phone;
    private String specialty;
    private String imageName;
}