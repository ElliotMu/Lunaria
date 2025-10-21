package universite_paris8.iut.epereira.lunaria.modele.Craft;

import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Planche;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.HacheBois;

public class CraftHacheBoisFactory extends CraftFactory {
    public CraftHacheBoisFactory(){
        super(new HacheBois());
        super.addItem(new Planche(),30);
    }
}
