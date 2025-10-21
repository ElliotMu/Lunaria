package universite_paris8.iut.epereira.lunaria.modele.items.Consommables.BlocFactory;

import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Herbe;

public class HerbeFactory extends BlocFactory {
    @Override
    public Item creerBloc() {
        return new Herbe();
    }
}
