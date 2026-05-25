package tdd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameTest {

	Game game;
	static int NOMBRE_TIRS = 20;
	
	@BeforeEach
	void init() {
		game = new Game();
	}

	@Test
	void test_aucune_quille() {
		game.roll(0,0);
		assertEquals(0, game.score());
	}
	
	@Test
	void test_une_quille() {
		game.roll(1,0);
		assertEquals(1, game.score());
	}
	
	@Test
	void test_cinq_quilles() {
		game.roll(5,0);
		assertEquals(5, game.score());
	}
	
	@Test
	void test_vingt_quilles_sansSpare_sansStrike() {
		for (int i = 0; i<20; i++) {
			game.roll(1,i);
		}
		assertEquals(20, game.score());
	}

}
