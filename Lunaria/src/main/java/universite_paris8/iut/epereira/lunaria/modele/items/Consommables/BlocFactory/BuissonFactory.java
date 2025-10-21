package universite_paris8.iut.epereira.lunaria.modele.items.Consommables.BlocFactory;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Buisson;

public class BuissonFactory extends BlocFactory {
    @Override
    public Item creerBloc() {
        return new Buisson();
    }
}
