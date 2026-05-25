package entites;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class ListeIngredients<T> {
	private List<T> ingredients;

    public ListeIngredients() {
        this.ingredients = new ArrayList<>();
    }

    public void add(T ingredient) {
        this.ingredients.add(ingredient);
    }

    public void remove(T ingredient) {
        this.ingredients.remove(ingredient);
    }

    public boolean contains(T ingredient) {
        return this.ingredients.contains(ingredient);
    }

    @Override
    public Iterator<T> iterator() {
        return ingredients.iterator();
    }

    public List<T> getIngredients() {
        return ingredients;
    }
}
