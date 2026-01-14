package business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import business.businessHaushaltroboter.Haushaltsroboter;

class test {
	
	Haushaltsroboter hausreboter;

	@BeforeEach
	void setUp() throws Exception {
		
		String[] arr = {"rot", "orang"};
	
		this.hausreboter = new Haushaltsroboter("12385", 2550, "pflegeroboter", "aktiv", arr);
		
	}

	@AfterEach
	void tearDown() throws Exception {
	
		this.hausreboter = null;
	}

	@Test
	void test() {
		assertTrue(()->this.hausreboter.getName().equals("Querenburg"));
	}

	@Test
	void test2() {
		assertThrows(IllegalArgumentException.class, ()-> 
		  new Haushaltsroboter("12385",2550, "pflegeroboter", "aktiv", null));
	}


}
