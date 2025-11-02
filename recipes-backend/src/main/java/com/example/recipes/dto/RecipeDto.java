package com.example.recipes.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecipeDto {
    private Long id;
    private String title;
    private String cuisine;
    private Integer cookTimeMinutes;
    private String instructions;
    private List<String> tags;
    private String image;
}
