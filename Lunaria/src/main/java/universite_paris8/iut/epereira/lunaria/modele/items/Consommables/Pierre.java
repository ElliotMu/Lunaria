package universite_paris8.iut.epereira.lunaria.modele.items.Consommables;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;
import universite_paris8.iut.epereira.lunaria.modele.items.ItemPlacable;


//id:0-19 = blocs, 20-29 =armes, 30-39=outils

public class Pierre extends ItemPlacable {
    public Pierre() {
        super("Pierre", "Bloc de pierre",true,4,true);
    }
    @Override
    public boolean peutEtrePlaceSur(int typeBloc) {
        return typeBloc == 0;
    }

}
