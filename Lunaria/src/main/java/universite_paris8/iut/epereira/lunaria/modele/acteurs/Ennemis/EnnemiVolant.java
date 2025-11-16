package universite_paris8.iut.epereira.lunaria.modele.acteurs.Ennemis;

import universite_paris8.iut.epereira.lunaria.modele.ConfigurationJeu;
import universite_paris8.iut.epereira.lunaria.modele.Environement;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;

import java.util.Map;
import java.util.Queue;
import java.util.Set;

import static universite_paris8.iut.epereira.lunaria.modele.ConfigurationJeu.rdm;

public abstract class EnnemiVolant extends Ennemi {
    private final double altitudeCible = 120; // position centrale pour oscillation
    private final double amplitudeVol = 100; // variation maximale autour de la position centrale


    public EnnemiVolant(int pv, int v, int degats, int range, double x, double y, int cooldown) {
        super(pv, v, degats, range,x, y, cooldown);
    }

    public  void deplacement() {
        switch (getMode()) {
            case MODE_INACTIF:
                // Ne bouge pas
                break;

            case MODE_AGGRESSIF:
                deplacementAggressif();
                break;

            case MODE_PATROUILLE:
                deplacementPatrouille();
                break;
        }

        changerModeAutomatiquement();
    }


@Override
public void deplacementPatrouille() {
    double distanceHero = Math.abs(getPosX() - Hero.getInstance().getPosX());

    // Si le héros est proche ET vivant, passer en mode agressif
    if (Hero.getInstance().getPv() > 0 && distanceHero < getDistanceDetection()) {
        changerMode(MODE_AGGRESSIF);
        return;
    }

    // Patrouiller autour du point central
    double distanceZone = Math.abs(getPosX() - getZonePatrouilleX());

    if (distanceZone > getRayonPatrouille()) {
        // Retourner vers le centre
        retournerCentre();
    } else {
        // Patrouiller dans la direction actuelle
        patrouillerDirection();
    }

    // Oscillation verticale douce en patrouille
    deplacementVerticalPatrouille();
}

    private void patrouillerDirection() {
        deplacerHorizontalement( getDirectionPatrouille() ?
                vitesseX*0.8:
                -vitesseX*0.8);

        if (getDirectionPatrouille()) {
            if (getPosX() >= getZonePatrouilleX() + getRayonPatrouille()) {
                setDirectionPatrouille(false);
            }
        } else {
            if (getPosX() <= getZonePatrouilleX() - getRayonPatrouille()) {
                setDirectionPatrouille(true);
            }
        }
    }

    private void retournerCentre() {
        deplacerHorizontalement(getPosX() < getZonePatrouilleX()?
                        vitesseX * 0.8: // Vitesse normale en patrouille
                        -vitesseX * 0.8);
    }

    private void deplacementVerticalPatrouille() {
        // Simple oscillation haut/bas
        if (getPosY() < altitudeCible - amplitudeVol) {
            setYProperty(getPosY() + 1); // Monte
        } else if (getPosY() > altitudeCible + amplitudeVol) {
            setYProperty(getPosY() - 1); // Descend
        } else {
            // Mouvement aléatoire léger dans la zone
            if (rdm.nextBoolean()) {
                setYProperty(getPosY() + 1);
            } else {
                setYProperty(getPosY() - 1);
            }
        }
    }

    public void deplacementAggressif()  {
        // Vérifier si le héros est mort
        if (Hero.getInstance().getPv() <= 0) {
            changerMode(MODE_PATROUILLE);
            return;
        }

        // Déplacement horizontal vers le héros
        double distanceX = Hero.getInstance().getPosX() - getPosX();
        if (Math.abs(distanceX) > 5) { // Seuil de proximité
            deplacerHorizontalement(distanceX>0?
                    vitesseX * 1.1 :
                    -vitesseX * 1.1 );
        }

        // Déplacement vertical vers le héros
        double distanceY = Hero.getInstance().getPosY() - getPosY();
        double vitesseVerticale = 2.5; //pour descendre plus vite

        if (Math.abs(distanceY) > 10) { // Seuil de proximité vertical
            setYProperty(distanceY>0 ?
                    getPosY() + vitesseVerticale :  // Descendre vers le héros
                    getPosY() - vitesseVerticale);  // Monter vers le héros
        }
    }

    public void deplacementSimple() {
        deplacerHorizontalement(getPosX() < Hero.getInstance().getPosX()?
                        vitesseX:
                        -vitesseX);
    }

    @Override
    public void explorerMouvements(Point current, Queue<Point> queue, Set<Point> visited, Map<Point, Point> parent) {
        double dx = Hero.getInstance().getPosX() - getPosX();
        double dy = Hero.getInstance().getPosY() - getPosY();

        double directionX = Math.signum(dx);
        double directionY = Math.signum(dy);

        // Déplacement horizontal
        deplacerHorizontalement(directionX * getVitesseX());

        // Déplacement vertical "volant"
        double nouvelleY = getPosY() + directionY * 1.2;
        setYProperty(nouvelleY);

        updateVisualPosition();
    }



}
