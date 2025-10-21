package universite_paris8.iut.epereira.lunaria.modele.items.Consommables.BlocFactory;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Planche;

public class PlancheFactory extends BlocFactory {
    @Override
    public Item creerBloc() {
        return new Planche();
    }
}
