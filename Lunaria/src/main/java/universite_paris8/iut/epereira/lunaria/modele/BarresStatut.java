package universite_paris8.iut.epereira.lunaria.modele;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.effect.Glow;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.util.Duration;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;

public class BarresStatut extends Pane {

    // Classe interne pour une barre individuelle
    private static class BarreIndividuelle extends Pane {
        private Rectangle barreFond;
        private Rectangle barreValeur;
        private Text label;
        private final int valeurMax;
        private int valeurActuelle;
        private final Color couleurPrincipale;
        private final String nom;


        public BarreIndividuelle(String nom, int valeurMax, int largeur, int hauteur, Color couleurPrincipale) {
            this.nom = nom;
            this.valeurMax = valeurMax;
            this.valeurActuelle = valeurMax;
            this.couleurPrincipale = couleurPrincipale;
            initLabel(nom, valeurMax);
            initFond(largeur, hauteur);
            initValeur(largeur, hauteur, couleurPrincipale);
            initPlacement();

            getChildren().addAll(label, barreFond, barreValeur);
            setPrefSize(largeur, hauteur + 20); // +20 pour le label
        }

        private void initPlacement() {
            label.setY(-5);
            barreFond.setY(5);
            barreValeur.setY(5);
        }

        private void initValeur(int largeur, int hauteur, Color couleurPrincipale) {
            barreValeur = new Rectangle(largeur, hauteur);
            barreValeur.setFill(couleurPrincipale);
        }

        private void initFond(int largeur, int hauteur) {
            barreFond = new Rectangle(largeur, hauteur);
            barreFond.setFill(Color.DARKGRAY);
            barreFond.setStroke(Color.BLACK);
            barreFond.setStrokeWidth(1);
        }

        private void initLabel(String nom, int valeurMax) {
            label = new Text(nom + ": " + valeurActuelle + "/" + valeurMax);
            label.setFont(Font.font(12));
            label.setFill(Color.WHITE);
        }

        public void mettreAJour(int nouvelleValeur) {
            int ancienneValeur = this.valeurActuelle;

            // Limiter la valeur entre 0 et max
            this.valeurActuelle = Math.max(0, Math.min(nouvelleValeur, valeurMax));

            label.setText(nom + ": " + valeurActuelle + "/" + valeurMax);

            double ratio = (double) valeurActuelle / valeurMax;
            double nouvelleWidth = barreFond.getWidth() * ratio;
            barreValeur.setWidth(nouvelleWidth);

            changementCouleur(ratio);
            effetVisuel(ancienneValeur);
        }

        private void effetVisuel(int ancienneValeur) {
            if (valeurActuelle < ancienneValeur) {
                // Perte de valeur - flash rouge
                FadeTransition flash = new FadeTransition(Duration.millis(150), barreValeur);
                flash.setFromValue(0.4);
                flash.setToValue(1.0);
                flash.play();
            } else if (valeurActuelle > ancienneValeur) {
                // Gain de valeur - effet glow
                barreValeur.setEffect(new Glow(0.8));
                Timeline removeGlow = new Timeline(
                        new KeyFrame(Duration.millis(500), e -> barreValeur.setEffect(null))
                );
                removeGlow.play();
            }
        }

        private void changementCouleur(double ratio) {
            Color couleurActuelle;
            if (ratio < 0.25) {
                couleurActuelle = Color.RED;
            } else if (ratio < 0.5) {
                couleurActuelle = Color.ORANGE;
            } else {
                couleurActuelle = couleurPrincipale;
            }
            barreValeur.setFill(couleurActuelle);
        }
    }
    // Les deux barres
    private final BarreIndividuelle barreVie;
    private final BarreIndividuelle barreFaim;

    public BarresStatut(int faimMax, int largeur, int hauteurBarre) {
        VBox container = new VBox(10); // Espacement de 10 pixels entre les barres
        // Créer les barres
        barreVie = new BarreIndividuelle("Vie", Hero.getInstance().getPv(), largeur, hauteurBarre, Color.LIMEGREEN);
        barreFaim = new BarreIndividuelle("Faim", faimMax, largeur, hauteurBarre, Color.CHOCOLATE);
        container.getChildren().addAll(barreVie, barreFaim);
        getChildren().add(container);
        setPrefSize(largeur, (hauteurBarre + 30) * 2); // +30 pour labels et espacement
    }

    // Méthodes publiques pour mettre à jour les barres
    public void mettreAJourVie(int nouveauxPV) {
        barreVie.mettreAJour(nouveauxPV);
    }

    public void mettreAJourFaim(int nouvelleFaim) {
        barreFaim.mettreAJour(nouvelleFaim);
    }

    public void mettreAJour(int nouveauxPV, int nouvelleFaim) {
        mettreAJourVie(nouveauxPV);
        mettreAJourFaim(nouvelleFaim);
    }

}