package universite_paris8.iut.epereira.lunaria.modele.items.Consommables;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;
import universite_paris8.iut.epereira.lunaria.modele.items.ItemPlacable;

//id:0-19 = blocs, 20-29 =armes, 30-39=outils

public class Buche extends Item {
    public Buche() {
        super("Buche", "Bloc de bois non transformé",false,5,true);
    }
    @Override
    public void utiliser(int tuileX, int tuileY) {
    }
}
