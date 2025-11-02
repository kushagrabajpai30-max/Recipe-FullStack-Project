package com.example.recipes.controller;

import com.example.recipes.dto.RecipeDto;
import com.example.recipes.entity.Recipe;
import com.example.recipes.service.RecipeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
@Slf4j
public class RecipeController {

    private final RecipeService recipeService;

    @PostMapping("/load")
    public ResponseEntity<?> loadRecipes() {
        List<Recipe> saved = recipeService.loadAllFromThirdParty();
        return ResponseEntity.status(HttpStatus.CREATED).body("Loaded " + saved.size() + " recipes");
    }

    @GetMapping("/search")
    public ResponseEntity<Page<RecipeDto>> search(
            @RequestParam(value = "q", required = false, defaultValue = "") String q,
            @RequestParam(value = "page", required = false, defaultValue = "0") int page,
            @RequestParam(value = "size", required = false, defaultValue = "20") int size) {
        Page<RecipeDto> result = recipeService.search(q, page, size);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecipeDto> getById(@PathVariable("id") Long id) {
        RecipeDto dto = recipeService.findById(id);
        return ResponseEntity.ok(dto);
    }
}
