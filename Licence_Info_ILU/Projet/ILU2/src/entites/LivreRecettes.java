package entites;

import java.util.ArrayList;
import java.util.List;

public class LivreRecettes {
	private List<Recette> recettes;

    public LivreRecettes() {
        this.recettes = new ArrayList<>();
    }

    public void ajouterRecette(Recette recette) {
        recettes.add(recette);
    }

    public void supprimerRecette(Recette recette) {
        recettes.remove(recette);
    }

    public List<Recette> getRecettes() {
        return recettes;
    }

    public List<Recette> chercherRecettesParIngredients(List<Ingredient> ingredients) {
        List<Recette> resultats = new ArrayList<>();
        for (Recette recette : recettes) {
            int matchCount = 0;
            for (Ingredient recetteIngredient : recette.getIngredients().getIngredients()) {
                for (Ingredient ingredient : ingredients) {
                    if (recetteIngredient.getNom().equals(ingredient.getNom()) &&
                        recetteIngredient.getQuantite() <= ingredient.getQuantite()) {
                        matchCount++;
                    }
                }
            }
            if (matchCount >= recette.getIngredients().getIngredients().size() - 2) {
                resultats.add(recette);
            }
        }
        return resultats;
    }
}
