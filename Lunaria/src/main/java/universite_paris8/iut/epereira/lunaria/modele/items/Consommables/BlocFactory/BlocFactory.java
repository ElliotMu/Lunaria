package universite_paris8.iut.epereira.lunaria.modele.items.Consommables.BlocFactory;

import universite_paris8.iut.epereira.lunaria.modele.Item;

public abstract class BlocFactory {

    public abstract Item creerBloc();

    public Item obtenirBloc() {
        Item bloc = creerBloc();
        return bloc;
    }

    public Item[] creerPlusieurs(int quantite) {
        Item[] blocs = new Item[quantite];
        for (int i = 0; i < quantite; i++) {
            blocs[i] = creerBloc();
        }
        return blocs;
    }
}