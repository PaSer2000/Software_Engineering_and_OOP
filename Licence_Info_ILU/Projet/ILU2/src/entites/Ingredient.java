package entites;

public class Ingredient {
    private String nom;
    private double quantite;
    private String uniteMesure;

    public Ingredient(String nom, double quantite, String uniteMesure) {
        this.nom = nom;
        this.quantite = quantite;
        this.uniteMesure = uniteMesure;
    }

    public String getNom() {
        return nom;
    }

    public double getQuantite() {
        return quantite;
    }
    
    public String getUniteMesure() {
    	return uniteMesure;
    }

    public void setQuantite(double quantite) {
        this.quantite = quantite;
    }
}
