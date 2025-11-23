package tester;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import steele.Type_A_GameObject;

class Type_A_GameObjectTester {
	Type_A_GameObject typeA;
	
	@BeforeEach
	void setUp() throws Exception {
		typeA = new Type_A_GameObject(100, 100);
	}

	@Test
	void testCreation() {
		assertNotNull(typeA);
		assertEquals(100, typeA.getX());
		assertEquals(100, typeA.getY());
	}

}
