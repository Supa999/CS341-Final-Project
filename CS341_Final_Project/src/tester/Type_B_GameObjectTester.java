package tester;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import steele.Type_B_GameObject;

class Type_B_GameObjectTester {
	Type_B_GameObject typeB;
	
	@BeforeEach
	void setUp() throws Exception {
		typeB = new Type_B_GameObject(150, 150);
	}

	@Test
	void testCreation() {
		assertNotNull(typeB);
		assertEquals(150, typeB.getX());
		assertEquals(150, typeB.getY());
	}

}
