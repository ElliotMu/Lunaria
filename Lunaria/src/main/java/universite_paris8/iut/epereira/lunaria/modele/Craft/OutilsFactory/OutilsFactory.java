package universite_paris8.iut.epereira.lunaria.modele.Craft.OutilsFactory;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Arme;

public interface OutilsFactory {
    public Arme creerEpee();
    public Item creerHache();
    public Item creerPioche();
}

