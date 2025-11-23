package tester;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import steele.Type_C_GameObject;

class Type_C_GameObjectTester {
	Type_C_GameObject typeC;
	
	@BeforeEach
	void setUp() throws Exception {
		typeC = new Type_C_GameObject(200, 200);
	}

	@Test
	void testCreation() {
		assertNotNull(typeC);
		assertEquals(200, typeC.getX());
		assertEquals(200, typeC.getY());
	}

}
