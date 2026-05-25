package domain;

public class LivreRecettes {
	
	private Recette[] listeRecettes;
	public static final int NB_RECETTES = 50;
	
	/*------------------------------------------------------------------------------------------------------------*/

	public LivreRecettes() {
		listeRecettes = new Recette[NB_RECETTES];
	}
	
	/*------------------------------------------------------------------------------------------------------------*/

	public Recette[] getRecettes() {
		return listeRecettes;
	}
	
	/*------------------------------------------------------------------------------------------------------------*/
	
	public boolean ajouterRecette(Recette r) {

		boolean existe = false;
		for (int i = 0; i < listeRecettes.length; i++ ) {
			if (r.equals(listeRecettes[i])) {
				existe = true;
			}
		}

		boolean ajoutee= false;
		if (!existe) {
			for (int i = 0; i < listeRecettes.length && !ajoutee; i++) {
				if (listeRecettes[i] == null) {
					listeRecettes[i] = r;
					ajoutee = true;
				}
			}
		}
		return ajoutee;
	}
	
	/*------------------------------------------------------------------------------------------------------------*/

	public String eliminerRecette(int recetteAEliminer) {
		if (listeRecettes[recetteAEliminer] != null) {
			String nomRecette = listeRecettes[recetteAEliminer].getNom();
			listeRecettes[recetteAEliminer] = null;
			return nomRecette;
		} else {
			return null;
		}
	}

	/*------------------------------------------------------------------------------------------------------------*/
	
	public synchronized String editerRecette(int recetteAEditer, Recette nouvelleRecette) {
		if (listeRecettes[recetteAEditer] != null) {
			String nomRecette = listeRecettes[recetteAEditer].getNom();
			nouvelleRecette.setNom("");
			listeRecettes[recetteAEditer] = nouvelleRecette;
			return nomRecette;
		} else {
			return null;
		}
	}
	
}
