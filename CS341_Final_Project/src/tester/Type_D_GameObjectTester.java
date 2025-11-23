package tester;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import steele.Type_D_GameObject;

class Type_D_GameObjectTester {
	Type_D_GameObject typeD;
	
	@BeforeEach
	void setUp() throws Exception {
		typeD = new Type_D_GameObject(100,100);
	}
	

	@Test
	void testCreation() {
		assertNotNull(typeD);
		assertEquals(100, typeD.getX());
		assertEquals(100, typeD.getY());
	}

}
