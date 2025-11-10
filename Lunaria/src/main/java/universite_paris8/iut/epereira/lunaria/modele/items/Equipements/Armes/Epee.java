package universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Armes;

import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Herbe;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Arme;

public abstract class Epee extends Arme {

    public Epee(String nom, String description, int id) {
        super(nom, description, id);
    }
    public void utiliser(int tuileX,int tuileY){
        if(Hero.getInstance().verifAttaque())
            Hero.getInstance().executerAttaque();
    }

}
