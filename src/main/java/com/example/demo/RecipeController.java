package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @PostMapping
    public Recipe addRecipe(@RequestBody Recipe recipe) {
        return recipeService.addRecipe(recipe);
    }
    @GetMapping("/{id}")
    public Recipe findById(@PathVariable String id){
        return recipeService.findById(id);
    }
    @PutMapping("/{id}")
    public Recipe updateRecipe(@PathVariable String id, @RequestBody Recipe recipe) {
        recipe.setId(id);
        return recipeService.updateRecipe(id, recipe);
    }
    @DeleteMapping("/{id}")
    public void deleteRecipe(@PathVariable String id) {
        recipeService.deleteRecipe(id);
    }
    @GetMapping("/tags/{tag}")
    public List<Recipe> findByTag(@PathVariable String tag){
        return recipeService.findByTagsContaining(tag);
    }
    @GetMapping
    public List<Recipe> findAll(){
        return recipeService.findAll();
    }
    @GetMapping("/name/{name}")
    public List<Recipe> findAllByName(@PathVariable String name){
        return recipeService.findByName(name);
    }
    @GetMapping("/ingredients/{ingredients}")
    public List<Recipe> findAllByIngredients(@PathVariable String ingredients){
        return recipeService.findByIngredientsContaining(ingredients);
    }
    @GetMapping("/prep-time-less-than")
    public List<Recipe> findAllByPrepTimeMinutesLessThanEqual(@RequestParam int prepTimeMinutes){
        return recipeService.findByPrepTimeMinutesLessThanEqual(prepTimeMinutes);
    }
    @PostMapping("/{id}/review")
    public Recipe addReview(@PathVariable String id, @RequestBody Review review){
        return recipeService.addReview(id, review);
    }

}
