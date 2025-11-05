package universite_paris8.iut.epereira.lunaria.modele.Craft;

import universite_paris8.iut.epereira.lunaria.modele.Craft.OutilsFactory.EquipementBoisFactory;
import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Planche;

public class CraftPiocheBoisFactory extends CraftFactory{
    public CraftPiocheBoisFactory() {
        super( new EquipementBoisFactory());
        super.addItem(new Planche(),30);
    }

    @Override
    public Item creerResultat() {
        return getOutilsFactory().creerPioche();
    }
}
