package com.example.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PersonEntity {

    private Long id;
    private String name;
    private String email;
    private LocalDateTime createdAt;
}
