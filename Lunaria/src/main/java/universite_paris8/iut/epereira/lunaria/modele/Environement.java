package universite_paris8.iut.epereira.lunaria.modele;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import universite_paris8.iut.epereira.lunaria.modele.Craft.*;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Ennemis.Adepte;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Ennemis.Aigle;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Ennemis.Ennemi;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.mobPassif.Aleksa;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.mobPassif.Mouton;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.mobPassif.PNJ;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Terre;
import java.util.ArrayList;
import java.util.List;

public class Environement {
    static private Environement uniqueInstance = null;
    private Terrain terrain;
    private Hero hero;
    private int width;
    private int height;
    private ArrayList<Acteur> acteurs;
    //rajouter une liste de spawns
    private ArrayList<PNJ> pnjs;
    private List<Acteur> acteursASupprimer = new ArrayList<>();
    private List<Ennemi> EnnemiASpawner = new ArrayList<>();
    // Spawner pour les ennemis
    private BooleanProperty etatJour;    //permet de savoir si on est le jour ou la nuit
    //true=jour, false=nuit
    private Inventaire marchand;
    private ArrayList<Craft> listeCraft;

    public Environement() {
        width = ConfigurationJeu.WIDTH_TILES * ConfigurationJeu.TAILLE_TUILE;
        height = ConfigurationJeu.HEIGHT_TILES * ConfigurationJeu.TAILLE_TUILE;
        this.terrain = new Terrain(width / ConfigurationJeu.TAILLE_TUILE, height / ConfigurationJeu.TAILLE_TUILE);
        this.hero = new Hero(this);
        hero.initialiserHero();
        pnjs = new ArrayList<>();
        acteurs = new ArrayList<>();
        listeCraft = new ArrayList<>();

        initListeCraft();
        InitActeurs();
        initEnnemieASpawner();

        this.etatJour =new SimpleBooleanProperty(true);
        this.etatJour.set(true);

        //poser de la terre dans l'inventaire pour tester les fonction de déplacement d'item dans l'inventaire
        //cette ligne peut etre mise en commentaire si les teste sont concluant
        initTest();
    }

    private void initEnnemieASpawner() {
        EnnemiASpawner.add( new Adepte(1, 1, 1, 50, this, hero, 0, 0,5));
        EnnemiASpawner.add(new Aigle(1, 1, 1, 50, this, hero, 0, 0,5));
        EnnemiASpawner.add(new Adepte(1, 1, 1, 50, this, hero, 0, 0,5));
    }

    private void initListeCraft() {
        listeCraft.add(new CraftHacheBois(this));
        listeCraft.add(new CraftPiocheBois(this));
        listeCraft.add(new CraftHachePierre(this));
        listeCraft.add(new CraftPiochePierre(this));
    }

    private void InitActeurs() {
        acteurs.add(new Mouton(20, 1, this, 500, 400));
        acteurs.add(new Aleksa(100, 1, this, 800, 400));
        acteurs.add(hero);
    }
    public Environement getInstanceof(){
        if (uniqueInstance == null)
            uniqueInstance = new Environement();
        return uniqueInstance;
    }

    public void update() { //faire agir tout le monde et supprimer les morts
        spawnerActeurs();
        supprimerActeursMarques();
        getHero().saciete();
    }

    public void spawnerActeurs() {
        for(Ennemi ennemi : EnnemiASpawner)
            ennemi.spawner();
    }

    public void marquerPourSuppression(Acteur acteur) {
        acteursASupprimer.add(acteur);
    }

    public void supprimerActeursMarques() {
        for (Acteur acteur : acteursASupprimer) {
            acteurs.remove(acteur);
        }
        acteursASupprimer.clear();
    }

    public boolean estPositionOccupeeParActeur(int tuileX, int tuileY) {
        for (Acteur acteur : getActeurs()) {
            if (acteur instanceof Hero) {
                int heroX = (int) (acteur.getPosX() / ConfigurationJeu.TAILLE_TUILE);
                int heroY = (int) (acteur.getPosY() / ConfigurationJeu.TAILLE_TUILE);

                if ((tuileX == heroX - 1
                        || tuileX == heroX
                        || tuileX == heroX + 1)
                        && (tuileY == heroY - 1
                        || tuileY == heroY
                        || tuileY == heroY + 1)) {
                    return true;
                } else {
                    int acteurX = (int) (acteur.getPosX() / ConfigurationJeu.TAILLE_TUILE);
                    int acteurY = (int) (acteur.getPosY() / ConfigurationJeu.TAILLE_TUILE);

                    if (tuileX == acteurX && tuileY == acteurY) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // GETTER :
    public List<Acteur> getActeursASupprimer() {
        return new ArrayList<>(acteursASupprimer);
    }

    public int getHeight() {
        return height;
    }

    public ArrayList<Acteur> getActeurs() {
        return acteurs;
    }

    public void ajouter(Acteur a) {
        acteurs.add(a);
    }

    public void retirer(Acteur a) {
        acteurs.remove(a);
    }

    public int getWidth() {
        return width;
    }

    public ArrayList<Craft> getListeCraft() {
        return listeCraft;
    }

    public Hero getHero() {
        return hero;
    }

    public ArrayList<PNJ> getPNJs() {
        for (Acteur pnj : getActeurs()) {
            if (pnj instanceof PNJ)
                pnjs.add((PNJ) pnj);
        }
        return pnjs;
    }

    public Terrain getTerrain() {
        return terrain;
    }

    public Inventaire getMarchand() {
        return marchand;
    }

    public void setMarchand(Inventaire marchand) {
        this.marchand = marchand;
        System.out.println("inv updated");
    }

    public boolean verifCasser(int x, int y) {
        Item itemEquipe = this.getHero().getInv().getItemEquipeSousFormeItem();

        if (itemEquipe == null) {
            return false;
        }

        int typeBloc = this.getTerrain().getTableau().get(getTerrain().getPos(x, y));
        return itemEquipe.peutCasser(typeBloc);
    }

    public void changerEtatJour() {
        if (etatJour.getValue())
            etatJour.set(false);
        else
            etatJour.set(true);
    }

    public BooleanProperty getEtatJour(){
        return etatJour;
    }



    public void initTest() {
        Item item = new Terre();
        hero.getInv().getListeditem().set(19, item);
        hero.getInv().getQuantite()[19].set(10);
    }

    public boolean placerBloc(int tuileX, int tuileY,Item itemEquipe) {
        if (itemEquipe != null)
            if (terrain.getTableau().get(terrain.getPos(tuileX, tuileY)) == 0) {
                if (hero.estDansRange(tuileX, tuileY)) {
                    int typeBloc = terrain.getTableau().get(terrain.getPos(tuileX, tuileY));

                    if (hero.getInv().getItemEquipeSousFormeItem().peutEtrePlaceSur(typeBloc)) {
                        hero.placerBloc(tuileX, tuileY);
                        return true;
                    }
                }
            }
        return false;
    }


}