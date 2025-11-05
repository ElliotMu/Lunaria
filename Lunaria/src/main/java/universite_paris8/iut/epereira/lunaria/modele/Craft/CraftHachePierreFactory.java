package universite_paris8.iut.epereira.lunaria.modele.Craft;

import universite_paris8.iut.epereira.lunaria.modele.Craft.OutilsFactory.EquipementPierreFactory;
import universite_paris8.iut.epereira.lunaria.modele.Environement;
import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Pierre;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Planche;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.Hache;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.HachePierre;

public class CraftHachePierreFactory extends CraftFactory {

    public CraftHachePierre() {
        super( new EquipementPierreFactory());
        super.addItem(new Planche(),10);
        super.addItem(new Pierre(), 30);
    }

    @Override
    public Item creerResultat() {
        return getOutilsFactory().creerHache();
    }
}
