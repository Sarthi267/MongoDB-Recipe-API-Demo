package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RecipeService {
    @Autowired
    private RecipeRepository recipeRepository;

    public List<Recipe> findAll(){
        return recipeRepository.findAll();
    }
    public Recipe findById(String id){
        return recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found at Id:" + id));
    }
    public Recipe addRecipe(Recipe recipe){
        return recipeRepository.save(recipe);
    }
    public void deleteRecipe(String id) {
        if(!recipeRepository.existsById(id)){
            throw new RuntimeException("Recipe does not exist with id: " + id);
        } else {
            recipeRepository.deleteById(id);
        }
    }
    public List<Recipe> findByName(String name){
        return recipeRepository.findByNameContaining(name);
    }
    public List<Recipe> findByIngredientsContaining(String ingredients){
        return recipeRepository.findByIngredientsContaining(ingredients);
    }
    public List<Recipe> findByPrepTimeMinutesLessThanEqual(int prepTimeMinutes){
        return recipeRepository.findByPrepTimeMinutesLessThanEqual(prepTimeMinutes);
    }
    public Recipe updateRecipe(String id, Recipe updatedRecipe) {
        if(!recipeRepository.existsById(id)){
            throw new RuntimeException("Recipe does not exist with id: " + id);
        }
        updatedRecipe.setId(id);
        return recipeRepository.save(updatedRecipe);
    }
    public List<Recipe> findByTagsContaining(String tags){
        return recipeRepository.findByTagsContaining(tags);
    }
    public Recipe addReview(String id, Review review){
      Recipe recipe = recipeRepository.findById(id)
              .orElseThrow(() -> new RuntimeException("Recipe not found at Id:" + id));

      if (recipe.getReviews()==null){
          recipe.setReviews(new ArrayList<>());
      }
      recipe.getReviews().add(review);
      return recipeRepository.save(recipe);
    }
}
