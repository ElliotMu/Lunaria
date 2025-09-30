package universite_paris8.iut.epereira.lunaria.modele.acteurs.Ennemis;

import universite_paris8.iut.epereira.lunaria.modele.Environement;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.ViandeDeMouton;

import static universite_paris8.iut.epereira.lunaria.modele.ConfigurationJeu.rdm;

public class Aigle extends EnnemiVolant{

    public Aigle(int pv, int v, int degat, int range, Environement env, Hero hero, double x, double y, int cooldown) {
        super(pv, v, degat, range, env, hero, x, y,cooldown);
        ecu.set(1);
    }

    @Override
    public void loot() {
        if (getPv() <= 0) {
            getEnv().getHero().getInv().ajouterItem(new ViandeDeMouton());
            getHero().setEcu(getHero().getEcu() + getEcu());
        }
    }

    @Override
    public void spawner() {
        if (!peutSpawn())
            return;

        double x = rdm.nextDouble() * getEnv().getWidth();
        double y = 110;
        int pv = 10 + rdm.nextInt(10);
        int vitesse = 1 + rdm.nextInt(2);
        int degats = 11 + rdm.nextInt(5);

        Aigle nouvelAigle = new Aigle(pv, vitesse, degats, getRange(), getEnv(), getHero(), x, y, getCooldown());
        getEnv().ajouter(nouvelAigle);
        setDernierSpawn(System.currentTimeMillis());
    }
    @Override
    public boolean conditionApp() {
        return this.getEnv().getEtatJour().getValue();
    }
}
