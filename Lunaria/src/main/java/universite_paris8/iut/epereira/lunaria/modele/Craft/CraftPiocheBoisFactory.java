package universite_paris8.iut.epereira.lunaria.modele.Craft;

import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Planche;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.PiocheBois;

public class CraftPiocheBoisFactory extends CraftFactory {
    public CraftPiocheBoisFactory() {
        super( new PiocheBois());
        super.addItem(new Planche(),30);
    }
}
