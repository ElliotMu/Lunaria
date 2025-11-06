package universite_paris8.iut.epereira.lunaria.modele.items.Consommables;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;


//id:0-19 = blocs, 20-29 =armes, 30-39=outils

public class Herbe extends Item  {
    public Herbe() {
        super("Herbe", "Bloc de terre recouvert d'herbe",true,2,true);
    }
    @Override
    public boolean peutEtrePlaceSur(int typeBloc) {
        return typeBloc == 0;
    }
    @Override
    public void utiliser(int tuileX, int tuileY) {
    }
}
