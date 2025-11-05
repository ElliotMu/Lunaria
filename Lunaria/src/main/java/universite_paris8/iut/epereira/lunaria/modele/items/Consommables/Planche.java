package universite_paris8.iut.epereira.lunaria.modele.items.Consommables;

import universite_paris8.iut.epereira.lunaria.modele.Item;


//id:0-19 = blocs, 20-29 =armes, 30-39=outils

public class Planche extends Item {
    public Planche() {
        super("Planche en bois", "Matériau de construction", false, 15, false);
    }

    @Override
    public boolean peutEtrePlaceSur(int typeBloc) {
        return typeBloc == 0;
    }
}
