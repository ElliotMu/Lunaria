package universite_paris8.iut.epereira.lunaria.modele.items;

import universite_paris8.iut.epereira.lunaria.modele.Environement;
import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.Terrain;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;

public class ItemPlacable extends Item {
    public ItemPlacable(String nom, String description, boolean destructible, int id, boolean consommableUneSeuleFois) {
        super(nom, description, destructible, id, consommableUneSeuleFois);
    }

    @Override
    public void utiliser(int tuileX, int tuileY) {
        placerBloc(tuileX,tuileY);
    }
    public void placerBloc(int tuileX, int tuileY) {
        if (Environement.getInstanceof().estPositionOccupeeParActeur(tuileX, tuileY)) {
            System.out.println("Impossible de placer un bloc sur un acteur !");
        } else {
           int positionEquipe = Hero.getInstance().getInv().getItemEquipe();

           // if (positionEquipe != -1) {
               // Item item = Hero.getInstance().getInv().getListeditem().get(positionEquipe);
                //int typeBloc = Terrain.getInstance().getTableau().get(Terrain.getInstance().getPos(tuileX, tuileY));

                // Vérification que l'item existe et peut être placé
                //if (item != null && item.peutEtrePlaceSur(typeBloc)) { // ✅ Correction ici
                    // Placer le bloc sur le terrain
                    Terrain.getInstance().changerTuile(id, tuileX, tuileY);

                    // Retirer un item de l'inventaire
                    Hero.getInstance().getInv().retirerItem(positionEquipe, 1);
                }
            }
}
