package universite_paris8.iut.epereira.lunaria.modele.items.Consommables;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Interfaces.Consommable;

public class ViandeDeMouton extends  Consommable {
    public ViandeDeMouton() {
        super("Viande Halal", "Traditionelle", false, 40, true);
    }
    @Override
    public void utiliser(int tuileX, int tuileY) {
        Hero.getInstance().restaurerFaim(getValeurNutritive());
        int placeItem=Hero.getInstance().getInv().getItemEquipe();
        Hero.getInstance().getInv().retirerItem(placeItem,1);
    }
    @Override
    public int getValeurNutritive() {
        return 30;
    }
    @Override
    public int getValeurGuerison() {
        return 0;
    }
}
