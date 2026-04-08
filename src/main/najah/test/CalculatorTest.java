package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import main.najah.code.Calculator;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

@Execution(ExecutionMode.CONCURRENT)
@TestMethodOrder(OrderAnnotation.class) 
class CalculatorTest {

    Calculator calc = new Calculator();

    @BeforeAll
    static void beforeAll() {
        System.out.println(">>> Before all tests: setup complete");
    }

    @AfterAll
    static void afterAll() {
        System.out.println(">>> After all tests: cleanup complete");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println(">>> Before each test: ready to run test");
    }

    @AfterEach
    void afterEach() {
        System.out.println(">>> After each test: test finished");
    }
    
    @Test
    @Order(1)
    @DisplayName("Add two positive numbers")
    void testAddTwoNumbers() {
        assertEquals(3, calc.add(1, 2));
    }

    @Test
    @Order(2)
    @DisplayName("Add multiple numbers")
    void testAddMultipleNumbers() {
        assertEquals(10, calc.add(1, 2, 3, 4));
    }

    @Test
    @Order(3)
    @DisplayName("Add no numbers returns 0")
    void testAddNoNumbers() {
        assertEquals(0, calc.add());
    }

    
    @Test
    @Order(4)
    @DisplayName("Divide two positive numbers")
    void divideValid() {
        assertEquals(2, calc.divide(6, 3));
    }

    @Test
    @Order(5)
    @DisplayName("Divide by zero should throw ArithmeticException")
    void divideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }

    @Test
    @Order(6)
    @DisplayName("Divide negative numbers")
    void divideNegative() {
        assertEquals(-2, calc.divide(-6, 3));
        assertEquals(-2, calc.divide(6, -3));
        assertEquals(2, calc.divide(-6, -3));
    }

    @Test
    @Order(7)
    @DisplayName("Divide zero by a number")
    void divideZeroNumerator() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @Order(8)
    @DisplayName("Division with remainder")
    void divideWithRemainder() {
        assertEquals(2, calc.divide(7, 3));
    }

   
    @Test
    @Order(9)
    @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
    @DisplayName("Factorial of 5 (valid)")
    void factorialValid() {
        assertEquals(120, calc.factorial(5));
    }

    @Test
    @Order(10)
    @DisplayName("Factorial with negative input throws exception")
    void factorialInvalid() {
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-3));
    }

    @Test
    @Order(11)
    @DisplayName("Factorial of 0")
    void factorialZero() {
        assertEquals(1, calc.factorial(0));
    }

    @Test
    @Order(12)
    @DisplayName("Factorial of 1")
    void factorialOne() {
        assertEquals(1, calc.factorial(1));
    }

    @Test
    @Order(13)
    @DisplayName("Factorial of 3")
    void factorialThree() {
        assertEquals(6, calc.factorial(3));
    }
}