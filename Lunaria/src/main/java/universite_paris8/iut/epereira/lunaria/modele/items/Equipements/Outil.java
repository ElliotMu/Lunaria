package universite_paris8.iut.epereira.lunaria.modele.items.Equipements;

import universite_paris8.iut.epereira.lunaria.modele.Environement;
import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.Terrain;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;

public abstract class Outil extends Item {
    public Outil(String nom, String description, boolean destructible, int id, boolean consommableUneSeuleFois) {
        super(nom, description, destructible, id, consommableUneSeuleFois);
    }

    public void utiliser(int tuileX, int tuileY) {
        if (verifCasser(tuileX, tuileY)) {// a deplacer dans pioche dans la fonction utiliser
            if (Hero.getInstance().estDansRange(tuileX, tuileY)) {
                Hero.getInstance().casserBloc(Terrain.getInstance().getTableau(), tuileX, tuileY);
            }
        }
    }
    public boolean verifCasser(int x, int y) {
        Item itemEquipe = Hero.getInstance().getInv().getItemEquipeSousFormeItem();

        if (itemEquipe == null) {
            return false;
        }

        int typeBloc = Terrain.getInstance().getTableau().get(Terrain.getInstance().getPos(x, y));
        return itemEquipe.peutCasser(typeBloc);
    }
    public abstract boolean peutCasser(int typeBloc);
}
