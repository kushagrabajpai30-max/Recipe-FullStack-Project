package com.example.recipes.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recipes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Recipe {
    @Id
    private Long id;

    private String title;
    private String cuisine;
    private Integer cookTimeMinutes;

    @Column(length = 2000)
    private String instructions;

    private String tags;
    private String image;
}
