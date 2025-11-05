package universite_paris8.iut.epereira.lunaria.modele.Craft.OutilsFactory;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Arme;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Armes.EpeeEnBois;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Armes.EpeeEnPierre;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.HachePierre;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.PiochePierre;

public class EquipementPierreFactory implements OutilsFactory {

    @Override
    public Arme creerEpee() {
        return new EpeeEnPierre();
    }

    @Override
    public Item creerHache() {
        return new HachePierre();
    }

    @Override
    public Item creerPioche() {
        return new PiochePierre();
    }
}
