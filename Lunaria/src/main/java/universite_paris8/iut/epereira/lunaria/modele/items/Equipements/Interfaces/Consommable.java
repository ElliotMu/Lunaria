package universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Interfaces;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;

public abstract class Consommable extends Item {

    public Consommable(String nom, String description, boolean destructible, int id, boolean consommableUneSeuleFois) {
        super(nom, description, destructible, id, consommableUneSeuleFois);
    }

    public abstract void utiliser(int tuileX, int tuileY);
    public abstract int getValeurNutritive();
    public abstract int getValeurGuerison();
}