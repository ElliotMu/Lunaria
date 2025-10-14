package universite_paris8.iut.epereira.lunaria.modele.acteurs.Ennemis;

import universite_paris8.iut.epereira.lunaria.modele.Environement;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.ViandeDeMouton;

import static universite_paris8.iut.epereira.lunaria.modele.ConfigurationJeu.rdm;

public class Adepte extends EnnemiTerrestre {

    public Adepte(int pv, int v, int degat, int range, double x, double y, int cooldown) {
        super(pv, v, degat, range, x, y, cooldown);
        ecu.set(2);
    }

    @Override
    public void loot() {
        if (getPv() <= 0) {
            Hero.getInstance().getInv().ajouterItem(new ViandeDeMouton());
            Hero.getInstance().setEcu(Hero.getInstance().getEcu() + getEcu());
        }
    }

    @Override
    public void spawner() {
        if (!peutSpawn())
            return;

        double x = rdm.nextDouble() * Environement.getInstanceof().getWidth();
        double y = trouverHauteurSol(x) - 20;
        int pv = 15 + rdm.nextInt(10);
        int vitesse = 1 + rdm.nextInt(2);
        int degats = 8 + rdm.nextInt(5);

        Adepte nouvelAdepte = new Adepte(pv, vitesse, degats, range, x, y, getCooldown());
        Environement.getInstanceof().ajouter(nouvelAdepte);
        setDernierSpawn(System.currentTimeMillis());
    }

    @Override
    public boolean conditionApp() {
        return !Environement.getInstanceof().getEtatJour().getValue();
    }

}
