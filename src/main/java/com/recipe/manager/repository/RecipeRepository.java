package com.recipe.manager.repository;

import com.recipe.manager.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    
    List<Recipe> findByNameContainingIgnoreCase(String name);
    
    List<Recipe> findByCuisineIgnoreCase(String cuisine);
    
    @Query("SELECT DISTINCT r FROM Recipe r JOIN r.ingredients i WHERE i.name LIKE %:ingredientName%")
    List<Recipe> findByIngredientName(@Param("ingredientName") String ingredientName);
    
    @Query("SELECT DISTINCT r.cuisine FROM Recipe r ORDER BY r.cuisine")
    List<String> findAllDistinctCuisines();
}

