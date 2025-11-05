package universite_paris8.iut.epereira.lunaria.modele.Craft.OutilsFactory;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Arme;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Armes.EpeeEnBois;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.HacheBois;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.PiocheBois;

public class EquipementBoisFactory implements OutilsFactory {
    @Override
    public Arme creerEpee() {
        return new EpeeEnBois();
    }

    @Override
    public Item creerHache() {
        return new HacheBois();
    }

    @Override
    public Item creerPioche() {
        return new PiocheBois();
    }

}
