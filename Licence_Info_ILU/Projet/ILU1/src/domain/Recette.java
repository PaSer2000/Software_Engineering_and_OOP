package domain;

public class Recette {
    private String nom;
    private int nombrePersonnes;
    private String tempsRecette;
	private int nombreIngredients;
	private int nombreEtapes;
	private String[] ingredients;
	private String[] quantites;
	private String[] etapes;
    
	/*------------------------------------------------------------------------------------------------------------*/
    
    public String getNom() {
		return nom;
	}
	
	public void setNom(String nom) {
		if(nom != null) {
			this.nom = nom;
		}
	}
   
	/*------------------------------------------------------------------------------------------------------------*/
	
    public int getNombrePersonnes() {
		return nombrePersonnes;
	}
    
	public void setNombrePersonnes(int nombrePersonnes) {
		if(nombrePersonnes > 0) {
			this.nombrePersonnes = nombrePersonnes;
		}
	}
    
	/*------------------------------------------------------------------------------------------------------------*/

    public String getTempsRecette() {
		return tempsRecette;
	}
    
	public void setTempsRecette(String tempsRecette) {
		if(tempsRecette != null) {
			this.tempsRecette = tempsRecette;
		}
	}
    
	/*------------------------------------------------------------------------------------------------------------*/

    public int getNombreIngredients() {
		return nombreIngredients;
	}
    
	public void setNombreIngredients(int nombreIngredients) {
		if(nombreIngredients > 0) {
			this.nombreIngredients = nombreIngredients;
		}
	}
	
	/*------------------------------------------------------------------------------------------------------------*/

    public int getNombreEtapes() {
		return nombreEtapes;
	}
    
	public void setNombreEtapes(int nombreEtapes) {
		if(nombreEtapes > 0) {
			this.nombreEtapes = nombreEtapes;
		}
	}
    
	/*------------------------------------------------------------------------------------------------------------*/
	
    public String[] getTabIngredients() {
		return ingredients;
	}
    
    public String[] getTabQuantites() {
		return quantites;
	}
    
    public void setTabIngredients(String[] ingredients, String[] quantites) {
    	
    	if( ingredients.length == quantites.length) {
    		this.ingredients = ingredients;
    		this.quantites = quantites;
    	}
    }
    
	/*------------------------------------------------------------------------------------------------------------*/

    public String[] getTabEtapes() {
		return etapes;
	}
    
    public void setTabEtapes(String[] etapes) {
        this.etapes = etapes;  
    }
    
	/*------------------------------------------------------------------------------------------------------------*/

    public String toString() {
        return "Recette : " + nom + ", Nombre de personnes : " + nombrePersonnes +
               ", Temps de préparation : " + tempsRecette;
    }

}
