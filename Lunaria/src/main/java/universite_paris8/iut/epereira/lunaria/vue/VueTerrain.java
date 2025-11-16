package universite_paris8.iut.epereira.lunaria.vue;

import javafx.scene.image.Image;
import universite_paris8.iut.epereira.lunaria.controleur.Controleur;
import universite_paris8.iut.epereira.lunaria.modele.ConfigurationJeu;
import universite_paris8.iut.epereira.lunaria.modele.Environement;
import universite_paris8.iut.epereira.lunaria.modele.Terrain;


public class VueTerrain {
    private final Controleur controleur;


    public VueTerrain(Controleur controleur) {
        this.controleur = controleur;
        controleur.getTabJeu().setPrefWidth(ConfigurationJeu.WIDTH_SCREEN);
        controleur.getTabJeu().setPrefHeight(ConfigurationJeu.HEIGHT_SCREEN);
        controleur.getTilePaneId().setPrefWidth(ConfigurationJeu.WIDTH_SCREEN);
        controleur.getTilePaneId().setPrefHeight(ConfigurationJeu.HEIGHT_TILES);

    }
}