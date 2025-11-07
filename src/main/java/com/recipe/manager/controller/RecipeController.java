package com.recipe.manager.controller;

import com.recipe.manager.model.Ingredient;
import com.recipe.manager.model.Recipe;
import com.recipe.manager.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/recipes")
public class RecipeController {
    
    @Autowired
    private RecipeService recipeService;
    
    // Web Controllers
    @GetMapping
    public String listRecipes(Model model, @RequestParam(required = false) String search,
                             @RequestParam(required = false) String searchType) {
        List<Recipe> recipes;
        
        if (search != null && !search.isEmpty()) {
            if ("ingredient".equals(searchType)) {
                recipes = recipeService.searchByIngredient(search);
            } else if ("cuisine".equals(searchType)) {
                recipes = recipeService.searchByCuisine(search);
            } else {
                recipes = recipeService.searchByName(search);
            }
        } else {
            recipes = recipeService.getAllRecipes();
        }
        
        model.addAttribute("recipes", recipes);
        model.addAttribute("cuisines", recipeService.getAllCuisines());
        return "recipes/list";
    }
    
    @GetMapping("/new")
    public String showRecipeForm(Model model) {
        model.addAttribute("recipe", new Recipe());
        return "recipes/form";
    }
    
    @GetMapping("/{id}")
    public String viewRecipe(@PathVariable Long id, Model model) {
        Optional<Recipe> recipe = recipeService.getRecipeById(id);
        if (recipe.isPresent()) {
            model.addAttribute("recipe", recipe.get());
            return "recipes/view";
        }
        return "redirect:/recipes";
    }
    
    @GetMapping("/{id}/edit")
    public String editRecipe(@PathVariable Long id, Model model) {
        Optional<Recipe> recipe = recipeService.getRecipeById(id);
        if (recipe.isPresent()) {
            model.addAttribute("recipe", recipe.get());
            return "recipes/form";
        }
        return "redirect:/recipes";
    }
    
    @PostMapping
    public String saveRecipe(@ModelAttribute Recipe recipe, 
                            BindingResult result, 
                            Model model,
                            RedirectAttributes redirectAttributes) {
        // Filter out empty ingredients before validation
        if (recipe.getIngredients() != null) {
            recipe.getIngredients().removeIf(ingredient -> 
                (ingredient.getName() == null || ingredient.getName().trim().isEmpty()) ||
                (ingredient.getQuantity() == null || ingredient.getQuantity().trim().isEmpty())
            );
            
            // Set recipe relationship for all ingredients
            for (Ingredient ingredient : recipe.getIngredients()) {
                ingredient.setRecipe(recipe);
            }
        }
        
        // Additional validation: ensure at least one ingredient
        if (recipe.getIngredients() == null || recipe.getIngredients().isEmpty()) {
            result.rejectValue("ingredients", "error.ingredients", "At least one ingredient is required");
        }
        
        // Validate the recipe
        if (result.hasErrors()) {
            model.addAttribute("recipe", recipe);
            return "recipes/form";
        }
        
        try {
            recipeService.saveRecipe(recipe);
            redirectAttributes.addFlashAttribute("success", "Recipe saved successfully!");
            return "redirect:/recipes";
        } catch (Exception e) {
            model.addAttribute("recipe", recipe);
            model.addAttribute("error", "Error saving recipe: " + e.getMessage());
            return "recipes/form";
        }
    }
    
    @PostMapping("/{id}/delete")
    public String deleteRecipe(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        recipeService.deleteRecipe(id);
        redirectAttributes.addFlashAttribute("success", "Recipe deleted successfully!");
        return "redirect:/recipes";
    }
    
    // REST API Controllers
    @GetMapping("/api")
    @ResponseBody
    public List<Recipe> getAllRecipesApi() {
        return recipeService.getAllRecipes();
    }
    
    @GetMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Recipe> getRecipeByIdApi(@PathVariable Long id) {
        Optional<Recipe> recipe = recipeService.getRecipeById(id);
        return recipe.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/api")
    @ResponseBody
    public Recipe createRecipeApi(@Valid @RequestBody Recipe recipe) {
        return recipeService.saveRecipe(recipe);
    }
    
    @PutMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Recipe> updateRecipeApi(@PathVariable Long id, 
                                                  @Valid @RequestBody Recipe recipeDetails) {
        Optional<Recipe> optionalRecipe = recipeService.getRecipeById(id);
        if (optionalRecipe.isPresent()) {
            Recipe recipe = optionalRecipe.get();
            recipe.setName(recipeDetails.getName());
            recipe.setDescription(recipeDetails.getDescription());
            recipe.setCuisine(recipeDetails.getCuisine());
            recipe.setPrepTime(recipeDetails.getPrepTime());
            recipe.setCookTime(recipeDetails.getCookTime());
            recipe.setServings(recipeDetails.getServings());
            recipe.setInstructions(recipeDetails.getInstructions());
            return ResponseEntity.ok(recipeService.saveRecipe(recipe));
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteRecipeApi(@PathVariable Long id) {
        recipeService.deleteRecipe(id);
        return ResponseEntity.noContent().build();
    }
}

