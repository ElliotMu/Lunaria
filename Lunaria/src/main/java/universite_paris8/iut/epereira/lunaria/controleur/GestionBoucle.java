package universite_paris8.iut.epereira.lunaria.controleur;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import universite_paris8.iut.epereira.lunaria.modele.Acteur;
import universite_paris8.iut.epereira.lunaria.modele.Environement;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;
import universite_paris8.iut.epereira.lunaria.vue.VueActeur;
import universite_paris8.iut.epereira.lunaria.vue.VueActeurFactory;

import java.util.List;

public class GestionBoucle {
    private final Controleur controleur;
    //game loop
    private Timeline gameLoop;

    private int compteurFrames = 0;
    private static final int FRAMES_PAR_SECONDE = 1000 / 15; // 15ms par frame = ~66.67 FPS
    private static final int FRAMES_POUR_60_SECONDES = FRAMES_PAR_SECONDE * 60;


    public GestionBoucle(Controleur controleur){
        this.controleur = controleur;
    }
    //création de la boucle de jeux
    public void creerBoucleDeJeu() {
        gameLoop = new Timeline(
                new KeyFrame(Duration.millis(15), e -> miseAJourJeu())
        );
        gameLoop.setCycleCount(Animation.INDEFINITE);
    }
    public void miseAJourJeu() {
        List<Acteur> acteursASupprimer = Environement.getInstanceof().getActeursASupprimer();
        supprimerActeruMort(acteursASupprimer);

        Environement.getInstanceof().supprimerActeursMarques();
        Environement.getInstanceof().update();
        controleur.getCamera().mettreAJourCamera();

        for (Acteur acteur : Environement.getInstanceof().getActeurs()) {
            VueActeur vueActeurExistante = controleur.getVueActeur(acteur);
            if (vueActeurExistante == null) {
                VueActeur nouvelleVue = VueActeurFactory.creerVue(acteur, controleur);
                controleur.getVuesActeurs().add(nouvelleVue);
            }
        }

        int i = 0;
        while (i < Environement.getInstanceof().getActeurs().size()) {
            Acteur a = Environement.getInstanceof().getActeurs().get(i);
            double oldX = a.getPosX();
            a.agit();
            double deltaX = a.getPosX() - oldX;

            VueActeur vueActeur = controleur.getVueActeur(a);
            if (vueActeur != null) {
                vueActeur.mettreAJourAnimation(a, deltaX);
            }

            i++;
        }

        controleur.getEcu().setText(Hero.getInstance().getEcu()+"");
        controleur.getBarreDeVieHero().mettreAJour(Hero.getInstance().getPv(),Hero.getInstance().getFaim());


        controleur.getBarreDeVieHero().mettreAJour(Hero.getInstance().getPv(),Hero.getInstance().getFaim());
        compteurFrames++;
        if (compteurFrames >= FRAMES_POUR_60_SECONDES) {
           Environement.getInstanceof().changerEtatJour();
            compteurFrames = 0; // Reset du compteur
        }

    }

    private void supprimerActeruMort(List<Acteur> acteursASupprimer) {
        for (Acteur acteur : acteursASupprimer) {
            VueActeur vueActeur = controleur.getVueActeur(acteur);
            if (vueActeur != null) {
                vueActeur.supprimerActeurVue(acteur);
            }
        }
    }

    // Démarrage
    public void demarrer() {
        gameLoop.play();
    }

    // Pause
    public void arreter() {
        gameLoop.stop();
    }

}