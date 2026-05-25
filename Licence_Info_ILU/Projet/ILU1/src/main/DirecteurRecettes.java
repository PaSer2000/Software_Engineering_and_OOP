package main;

import domain.LivreRecettes;
import domain.Recette;

public class DirecteurRecettes {
	
	private LivreRecettes livreRecettes;

	public DirecteurRecettes() {
		livreRecettes = new LivreRecettes();
	}
	
	public boolean ajouterRecette(Recette r) {
		return livreRecettes.ajouterRecette(r);
	}
	
	public String eliminerRecette(int recetteAEliminer) {
		return livreRecettes.eliminerRecette(recetteAEliminer);
	}
	
	public String editerRecette(int recetteAEditer, Recette r) {
		return livreRecettes.editerRecette(recetteAEditer, r);
	}
	
	public Recette[] getRecettes() {
		return livreRecettes.getRecettes();
	}
}
