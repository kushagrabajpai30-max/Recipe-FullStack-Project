package com.example.recipes.service;

import com.example.recipes.dto.RecipeDto;
import com.example.recipes.entity.Recipe;
import com.example.recipes.exception.NotFoundException;
import com.example.recipes.repository.RecipeRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RecipeService {

    private final WebClient dummyJsonWebClient;
    private final RecipeRepository recipeRepository;

    private static final String THIRD_PARTY_RECIPES_PATH = "/recipes";

    @Transactional
    @Retry(name = "default")
    @CircuitBreaker(name = "default", fallbackMethod = "loadFromThirdPartyFallback")
    public List<Recipe> loadAllFromThirdParty() {
        log.info("Fetching recipes from third-party API: {}", THIRD_PARTY_RECIPES_PATH);

        Map<String, Object> response = dummyJsonWebClient.get()
                .uri(THIRD_PARTY_RECIPES_PATH)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .timeout(Duration.ofSeconds(10))
                .block();

        if (response == null || !response.containsKey("recipes")) {
            log.warn("No recipes found in third party response");
            return Collections.emptyList();
        }

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> recipesRaw = (List<Map<String, Object>>) response.get("recipes");

        List<Recipe> recipes = recipesRaw.stream().map(this::mapToEntity).collect(Collectors.toList());

        List<Recipe> saved = recipeRepository.saveAll(recipes);
        log.info("Saved {} recipes into H2", saved.size());
        return saved;
    }

    public List<Recipe> loadFromThirdPartyFallback(Exception ex) {
        log.error("Fallback triggered for loadAllFromThirdParty due to: {}", ex.toString());
        return recipeRepository.findAll();
    }

    private Recipe mapToEntity(Map<String, Object> m) {
        Long id = m.get("id") instanceof Number ? ((Number)m.get("id")).longValue() : Long.parseLong(m.get("id").toString());
        String title = (String) m.getOrDefault("title", "");
        String cuisine = (String) m.getOrDefault("cuisine", "");
        Integer cook = null;
        Object cookObj = m.get("cookTimeMinutes");
        if (cookObj instanceof Number) cook = ((Number) cookObj).intValue();
        else if (cookObj != null) {
            try { cook = Integer.parseInt(cookObj.toString()); } catch (Exception ignored) {}
        }
        String instructions = (String) m.getOrDefault("instructions", "");
        @SuppressWarnings("unchecked")
        List<String> tagsList = (List<String>) m.getOrDefault("tags", Collections.emptyList());
        String tagsCsv = String.join(",", tagsList);
        String image = (String) m.getOrDefault("image", "");

        return Recipe.builder()
                .id(id)
                .title(title)
                .cuisine(cuisine)
                .cookTimeMinutes(cook)
                .instructions(instructions)
                .tags(tagsCsv)
                .image(image)
                .build();
    }

    public Page<RecipeDto> search(String q, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("title").ascending());
        Page<Recipe> p = recipeRepository.searchByTitleOrCuisine(q == null ? "" : q, pageable);
        return p.map(this::toDto);
    }

    public RecipeDto findById(Long id) {
        Recipe r = recipeRepository.findById(id).orElseThrow(() -> new NotFoundException("Recipe not found: " + id));
        return toDto(r);
    }

    private RecipeDto toDto(Recipe r) {
        List<String> tags = r.getTags() == null || r.getTags().isEmpty()
                ? Collections.emptyList()
                : Arrays.stream(r.getTags().split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toList());

        return RecipeDto.builder()
                .id(r.getId())
                .title(r.getTitle())
                .cuisine(r.getCuisine())
                .cookTimeMinutes(r.getCookTimeMinutes())
                .instructions(r.getInstructions())
                .tags(tags)
                .image(r.getImage())
                .build();
    }
}
