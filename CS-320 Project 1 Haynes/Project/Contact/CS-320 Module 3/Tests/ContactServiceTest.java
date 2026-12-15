package Tests;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import Contact.ContactService;

class ContactServiceTest {
	
	
	// clear the array list after each test
	@AfterEach
	void tearDown() throws Exception {
		ContactService.contactList.clear();
	}

	// callAddContact passing the first, last, phone, address then validate it
	@Test
	void testAddContact() {

		String firstName = "Leda"; 
		String lastName = "Guillermo"; 
		String phoneNumber = "1234567890"; 
		String address = "123 Fortune Ave";

		ContactService test = new ContactService();

		assertTrue(ContactService.contactList.isEmpty());

		test.addContact(firstName, lastName, phoneNumber, address);

		assertFalse(ContactService.contactList.isEmpty());
		assertEquals(0, ContactService.contactList.get(0).getContactID());
		assertEquals(firstName, ContactService.contactList.get(0).getFirstName());
		assertEquals(lastName, ContactService.contactList.get(0).getLastName());
		assertEquals(phoneNumber, ContactService.contactList.get(0).getPhoneNumber());
		assertEquals(address, ContactService.contactList.get(0).getAddress());

	}
	
	// Add 3 contacts via addContact delete object at ID 1
	@DisplayName("Test deleteContact")			  
	@Test void testDeleteContact() {
				  
		String firstName = "Leda"; 
		String lastName = "Guillermo"; 
		String phoneNumber = "1234567890"; 
		String address = "123 Fortune Ave";
		boolean testBool = false;
		  
		ContactService test = new ContactService();
		  
		assertTrue(ContactService.contactList.isEmpty());
		 
		test.addContact(firstName, lastName, phoneNumber, address);
		test.addContact(firstName, lastName, phoneNumber, address);
		test.addContact(firstName, lastName, phoneNumber, address);
		  
		assertEquals(3,ContactService.contactList.size());
		  
		test.deleteContact("1");
		  
		assertEquals(2,ContactService.contactList.size());
		 
		// loop through to look for ID
		for(int i = 0; i < ContactService.contactList.size(); i++) {
			if(ContactService.contactList.get(i).getContactID() == 1) {
				testBool = true;
			}
		}		
		assertFalse(testBool);				 
	}
	// create a contact and then validate the phone number and edit the phone and re validate
	@DisplayName("Test editing a phone number")
	@Test
	void testEditPhone() {
		
		String firstName = "Leda"; 
		String lastName = "Guillermo"; 
		String phoneNumber = "1234567890"; 
		String address = "123 Fortune Ave";
		  
		ContactService test = new ContactService();
		test.addContact(firstName, lastName, phoneNumber, address);
		
		assertEquals(phoneNumber, ContactService.contactList.get(0).getPhoneNumber());
		
		test.editNumber("0", "1987654321");
		assertEquals("1987654321", ContactService.contactList.get(0).getPhoneNumber());
	}
	// create a contact and then validate the Last name and edit the last name and re validate
	@DisplayName("Test editing a last name")
	@Test
	void testEditLast() {
		
		String firstName = "Leda"; 
		String lastName = "Guillermo"; 
		String phoneNumber = "1234567890"; 
		String address = "123 Fortune Ave";
		  
		ContactService test = new ContactService();
		test.addContact(firstName, lastName, phoneNumber, address);
		
		assertEquals(lastName, ContactService.contactList.get(0).getLastName());
		
		test.editLastName("0", "Test_Name");
		assertEquals("Test_Name", ContactService.contactList.get(0).getLastName());
	}
	// create a contact and then validate the first name and edit the first name and re validate
	@DisplayName("Test editing a first name")
	@Test
	void testEditFirst() {
		
		String firstName = "Leda"; 
		String lastName = "Guillermo"; 
		String phoneNumber = "1234567890"; 
		String address = "123 Fortune Ave";

		ContactService test = new ContactService();
		test.addContact(firstName, lastName, phoneNumber, address);
		
		assertEquals(firstName, ContactService.contactList.get(0).getFirstName());
		
		test.editFirstName("0", "Test_First");
		assertEquals("Test_First", ContactService.contactList.get(0).getFirstName());
	}
	// create a contact and then validate the address and edit the address and re validate
	@DisplayName("Test editing an address")
	@Test
	void testEditAddress() {
		
		String firstName = "Leda"; 
		String lastName = "Guillermo"; 
		String phoneNumber = "1234567890"; 
		String address = "123 Fortune Ave";

		ContactService test = new ContactService();
		test.addContact(firstName, lastName, phoneNumber, address);
		
		assertEquals(address, ContactService.contactList.get(0).getAddress());
		
		test.editAddress("0", "Test_Address");
		assertEquals("Test_Address", ContactService.contactList.get(0).getAddress());
	}
}

