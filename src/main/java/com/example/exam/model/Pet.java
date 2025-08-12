package com.example.exam.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Pet {
    private Long id;
    private String name;
    private String status;
}
