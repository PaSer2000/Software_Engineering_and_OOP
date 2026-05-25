package tdd;

public class Game {
	
	static int NOMBRE_TIRS = 20;
	int[] scores = new int[NOMBRE_TIRS];
	
	void roll(int nbQuillesAbattues, int niemeTir) {
		scores[niemeTir] = nbQuillesAbattues;
	}
		
	int score() {
		int total = 0;
		for (int i=0; i<NOMBRE_TIRS; i++) {
			total += scores[i];
		}
		return total;
	}
}
