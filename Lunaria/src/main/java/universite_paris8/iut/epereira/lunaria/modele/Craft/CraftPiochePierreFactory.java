package universite_paris8.iut.epereira.lunaria.modele.Craft;

import universite_paris8.iut.epereira.lunaria.modele.Craft.OutilsFactory.EquipementPierreFactory;
import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Pierre;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Planche;

public class CraftPiochePierreFactory extends CraftFactory {

    public CraftPiochePierreFactory() {
        super( new EquipementPierreFactory());
        super.addItem(new Planche(),10);
        super.addItem(new Pierre(),30);
    }


    @Override
    public Item creerResultat() {
        return getOutilsFactory().creerPioche();
    }
}
