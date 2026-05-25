package ilu2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculateurTest {
	
	Calculateur calculateur;

	@BeforeEach
	void setUp() throws Exception {
		calculateur = new Calculateur();
	}

	@Test
	void testITER_1() {
		assertEquals("42", calculateur.ajoute("42"));
	}
	
	@Test
	void testITER_2() {
		assertEquals("0", calculateur.ajoute(""));
	}
	
	@Test
	void testITER_3() {
		assertEquals("3", calculateur.ajoute("1,2"));
	}

	@Test
	void testITER_4() {
		assertEquals("6", calculateur.ajoute("1,2,3"));
	}

	@Test
	void testITER_5() {
		assertEquals("3", calculateur.ajoute("1,1000,2000,2"));
		assertEquals("1", calculateur.ajoute("1000,1,2000"));
	}
	
	@Test
	void testITER_6() {
		assertEquals("6", calculateur.ajoute("1, 2, 3"));
	}
	
	@Test
	void testITER_7() {
		assertEquals("erreur", calculateur.ajoute("-666"));
		assertEquals("erreur", calculateur.ajoute("7,-5"));
	}
}
