package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import main.najah.code.UserService;

class UserServiceSimpleTest {

	  @Test
	    @DisplayName("Valid email returns true")
	    void isValidEmailValid() {
	        UserService service = new UserService();
	        assertTrue(service.isValidEmail("user@example.com"), "Email should be valid");
	    }
	
	  @Test
	  @DisplayName("Null email returns false")
	  void isValidEmailNull() {
	      UserService service = new UserService();
	      assertFalse(service.isValidEmail(null));
	  }
	  @Test
	  @DisplayName("Email without @ returns false")
	  void isValidEmailNoAt() {
	      UserService service = new UserService();
	      assertFalse(service.isValidEmail("userexample.com"));
	  }
	  @Test
	  @DisplayName("Email without dot returns false")
	  void isValidEmailNoDot() {
	      UserService service = new UserService();
	      assertFalse(service.isValidEmail("user@examplecom"));
	  }

	  
	  @Test
	    @DisplayName("Authenticate valid and invalid credentials with multiple assertions")
	    void authenticateMultipleAssertions() {
	        UserService service = new UserService();
  
	        assertAll("Check authentication",
	            () -> assertEquals(true, service.authenticate("admin", "1234"), "Valid credentials should succeed"),
	            () -> assertEquals(false, service.authenticate("admin", "wrongpass"), "Wrong password should fail"),
	            () -> assertEquals(false, service.authenticate("user", "1234"), "Wrong username should fail")
	        );

	        assertThrows(IllegalArgumentException.class, () -> {
	            throw new IllegalArgumentException("Example exception");
	        });
	    }
}

