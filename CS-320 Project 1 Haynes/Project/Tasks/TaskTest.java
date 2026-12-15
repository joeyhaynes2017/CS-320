package Tests;

import static org.junit.Assert.assertEquals;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import TaskClass.Task;

class TaskTest {

	// good constructor
	@DisplayName("Good constructor")
	@Test
	void goodContsructor() {
		
        String id = "1";
      	String fullName = "Olympia Iris";
        String description = "This is a good description";

		
        Task tempTask = new Task(id, fullName, description);
        
		assertEquals(1, tempTask.getUniqueID());
		assertEquals(fullName, tempTask.getName());
		assertEquals(description, tempTask.getDescription());		
	}
	
	// invalid constructor with description too long
	@DisplayName("Invalid constructor")
	@Test
	void invalidContsructor() {
		
        String id = "1";
      	String fullName = "Olympia Iris"";
        String description = "Invalid description because the text is too long";
       
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Task(id, fullName, description);
        });		
	}
	
	// invalid constructor with long IDs
	@DisplayName("Invalid constructor with long ID")
	@Test
	void invalidIDConstruct() {
		
        String id = "10382750481234579";
      	String fullName = "Olympia Iris";
        String description = "description";
       
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Task(id, fullName, description);
        });       
	}
	// invalid constructor with null IDs
	@DisplayName("Invalid constructor with long ID")
	@Test
	void invalidNullConstruct() {
		
        String id = null;
      	String fullName = "Olympia Iris";
        String description = "description";
       
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Task(id, fullName, description);
        });       
	}
	
	// test setFullName with good input
	@DisplayName("Test a valid setName")
	@Test
	public void testGoodName() {
        String id = "1";
      	String fullName = "Olympia Iris";
        String description = "This is a good description";
		
        Task tempTask = new Task(id, fullName, description);  
        tempTask.setName("Test Name");        
        assertEquals("Test Name", tempTask.getName());
	}
	
	// test setFullName with null input
	@DisplayName("Test an invalid null setName")
	@Test
	public void testNullName() {
        String id = "1";
      	String fullName = "Olympia Iris";
        String description = "This is a good description";
		
        Task tempTask = new Task(id, fullName, description);         
        
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            tempTask.setName(null); 
        });	
	}
	
	// test setFullName with long input
	@DisplayName("Test an invalid long setName")
	@Test
	public void testLongName() {
        String id = "1";
      	String fullName = "Olympia Iris";
        String description = "This is a good description";
		
        Task tempTask = new Task(id, fullName, description);         
        
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            tempTask.setName("This name is incredibly long and why is this a name, anyway"); 
        });	
	}
	
	// test setFullName with empty string
	@DisplayName("Test an invalid empty setName")
	@Test
	public void testEmptyName() {
        String id = "1";
      	String fullName = "Olympia Iris";
        String description = "This is a good description";
		
        Task tempTask = new Task(id, fullName, description);         
        
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            tempTask.setName(""); 
        });	
	}
	
	// test setDescription with empty string
	@DisplayName("Test an invalid empty description")
	@Test
	public void testEmptyDescription() {
        String id = "1";
      	String fullName = "Olympia Iris";
        String description = "";                 
        
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Task(id, fullName, description);; 
        });	
	}
	
	// test setDescription with null string
	@DisplayName("Test an invalid empty description")
	@Test
	public void testNullDescription() {
        String id = "1";
      	String fullName = "Olympia Iris";
        String description = null;                 
        
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Task(id, fullName, description);; 
        });	
	}
	

}
