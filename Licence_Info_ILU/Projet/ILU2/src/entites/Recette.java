package entites;

import java.util.ArrayList;
import java.util.List;

public class Recette {
	private String nom;
    private ListeIngredients<Ingredient> ingredients;
    private List<Etape> etapes;

    public Recette(String nom) {
        this.nom = nom;
        this.ingredients = new ListeIngredients<>();
        this.etapes = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public ListeIngredients<Ingredient> getIngredients() {
        return ingredients;
    }

    public List<Etape> getEtapes() {
        return etapes;
    }

    public void ajouterEtape(String description) {
        this.etapes.add(new Etape(description));
    }

    public void ajouterIngredient(Ingredient ingredient) {
        this.ingredients.add(ingredient);
    }

    public void supprimerIngredient(Ingredient ingredient) {
        this.ingredients.remove(ingredient);
    }

    //CLASSE INTERNE ETAPE 
    public class Etape {
        private String description;

        public Etape(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}
