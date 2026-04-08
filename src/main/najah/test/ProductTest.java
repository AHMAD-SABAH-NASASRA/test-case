package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;





import main.najah.code.Product;

 class ProductTest {
    Product p;

    @Test
    @DisplayName("Constructor sets name and price correctly")
    void constructorValid() {
        Product p = new Product("Laptop", 1000);
        assertAll("Check product properties",
            () -> assertEquals("Laptop", p.getName()),
            () -> assertEquals(1000, p.getPrice())
        );
    }
    
    @Test
    @DisplayName("Constructor throws exception for negative price")
    void constructorInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Product("Laptop", -100);
        });
    }
    
    
    @Test
    @DisplayName("Apply valid discount correctly")
    void applyDiscountValid() {
        Product p = new Product("Tablet", 500);
        p.applyDiscount(30);
        assertEquals(30, p.getDiscount());
    }
    
    
    @Test
    @DisplayName("Get final price returns correct discounted price")
    void getFinalPriceValid() {
        Product p = new Product("Monitor", 200);
        p.applyDiscount(25);
        assertEquals(150, p.getFinalPrice(), 0.001);
    }
    
    
    
    
    @Test
    @DisplayName("Apply discount throws exception for negative discount")
    void applyDiscountNegative() {
        Product p = new Product("Tablet", 500);
        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(-10));
    }
    
    
    @Test
    @DisplayName("Apply discount throws exception for discount > 50")
    void applyDiscountTooHigh() {
        Product p = new Product("Tablet", 500);
        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(60));
    }
}
 
 
 
 