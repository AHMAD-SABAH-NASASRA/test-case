package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;

@Execution(ExecutionMode.CONCURRENT)
public class RecipeBookTest {

	 @Test
	    @DisplayName("getRecipes returns initialized array")
	    void getRecipesValid() {
	        RecipeBook book = new RecipeBook();
	        assertNotNull(book.getRecipes());
	        assertEquals(4, book.getRecipes().length);
	    }

	    @Test
	    @DisplayName("addRecipe adds recipe successfully")
	    void addRecipeValid() {
	        RecipeBook book = new RecipeBook();
	        Recipe r = new Recipe();
	        r.setName("Coffee");

	        boolean result = book.addRecipe(r);

	        assertTrue(result);
	        assertEquals(r, book.getRecipes()[0]);
	    }
	    
	    @Test
	    @DisplayName("addRecipe should not add duplicate recipe")
	    void addRecipeDuplicate() {
	        RecipeBook book = new RecipeBook();

	        Recipe r = new Recipe();
	        r.setName("Coffee");

	        book.addRecipe(r);       
	        boolean result = book.addRecipe(r);
	        assertFalse(result); 
	        }
	    
	    
	    @Test
	    @DisplayName("addRecipe fills array and prevents extra")
	    void addRecipeFillArray() {
	        RecipeBook book = new RecipeBook();
	        
	        for (int i = 0; i < 4; i++) {
	            Recipe r = new Recipe();
	            r.setName("Recipe" + i);
	            assertTrue(book.addRecipe(r));
	        }
	        
	        Recipe extra = new Recipe();
	        extra.setName("Extra");
	        assertFalse(book.addRecipe(extra));
	    }
	    
	    
	    
	    

	    @Test
	    @DisplayName("deleteRecipe returns recipe name when deleted")
	    void deleteRecipeValid() {
	        RecipeBook book = new RecipeBook();
	        Recipe r = new Recipe();
	        r.setName("Tea");

	        book.addRecipe(r);
	        String deletedName = book.deleteRecipe(0);

	        assertEquals("Tea", deletedName);
	    }

	    @Test
	    @DisplayName("deleteRecipe returns null when slot is empty")
	    void deleteRecipeNull() {
	        RecipeBook book = new RecipeBook();

	        String result = book.deleteRecipe(0); // ما أضفنا شيء

	        assertNull(result);
	    }
	    
	    
	    @Test
	    @DisplayName("editRecipe replaces recipe and returns old name")
	    void editRecipeValid() {
	        RecipeBook book = new RecipeBook();

	        Recipe oldRecipe = new Recipe();
	        oldRecipe.setName("Latte");

	        Recipe newRecipe = new Recipe();
	        newRecipe.setName("Mocha");

	        book.addRecipe(oldRecipe);
	        String oldName = book.editRecipe(0, newRecipe);

	        assertEquals("Latte", oldName);
	        assertEquals(newRecipe, book.getRecipes()[0]);
	    }
	    
	    @Test
	    @DisplayName("editRecipe returns null when slot is empty")
	    void editRecipeNull() {
	        RecipeBook book = new RecipeBook();

	        Recipe newRecipe = new Recipe();
	        newRecipe.setName("Mocha");

	        String result = book.editRecipe(0, newRecipe);

	        assertNull(result);
	    }
    
}