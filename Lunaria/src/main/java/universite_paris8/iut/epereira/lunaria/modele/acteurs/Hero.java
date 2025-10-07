package universite_paris8.iut.epereira.lunaria.modele.acteurs;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.beans.property.IntegerProperty;
import javafx.collections.ObservableList;
import javafx.util.Duration;
import universite_paris8.iut.epereira.lunaria.modele.*;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Ennemis.Ennemi;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Buisson;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Herbe;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Planche;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Terre;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Armes.EpeeEnBois;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Interfaces.Consommable;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.Hache;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.HacheBois;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.Pioche;
import universite_paris8.iut.epereira.lunaria.modele.items.Equipements.Outils.PiocheBois;

import java.util.ArrayList;

public class Hero extends Acteur {
    private Inventaire inv;
    private ArrayList<Boolean> actions;
    private boolean haut = false, bas = false, droite = false, gauche = false, inventaire = false, pause = false, attaque = false, interraction = false;
    private int range, degat, faim;
    private int compteurFaim = 0;
    private int compteurRegen = 0;
    private final int INTERVALLE_REGEN = 250;
    private final int INTERVALLE_FAIM = 150;
    private Item souris;
    private int quantiteItem;

    public Hero(Environement env) {
        super(100,10,env,100,300);
        actions = new ArrayList<>();
        inv = new Inventaire(27);
        remplirAction();
        range = 8;
        degat = 10;
        souris = null;
        quantiteItem = 0;
        faim = 200;
    }

    public void remplirAction() {
        actions.add(haut);
        actions.add(bas);
        actions.add(droite);
        actions.add(gauche);
        actions.add(inventaire);
        actions.add(pause);
        actions.add(attaque);
        actions.add(interraction);
    }

    @Override
    public void deplacement() {
        haut = actions.get(0);
        droite = actions.get(2);
        gauche = actions.get(3);

        appliquerGravite();

        if (haut && auSol) {
            vitesseY = SAUT;
            auSol = false;
        }

        deplacerVerticalement();

        double deltaX = 0;
        if (gauche) deltaX -= getVitesseX();
        if (droite) deltaX += getVitesseX();
        deplacerHorizontalement(deltaX);
    }

    @Override
    public void agit() {
        deplacement();
    }

    public void action(ObservableList<Integer> terrain,int tuileX, int tuileY, double dernierePosX, double dernierePosY){
        Item itemEquipe = inv.getItemEquipeSousFormeItem();
        if (itemEquipe == null) {
            return;
        }
        if (getEnv().verifCasser(tuileX,tuileY)) {
            if(estDansRange(tuileX, tuileY)) {
                casserBloc(terrain, tuileX, tuileY);
            }
        } else {
            if (verifAttaque()){
                    executerAttaque();
            }
        }
    }
    public boolean peutAttaquer() {
        return !attackOnCooldown;
    }

    public boolean executerAttaque() {
        if (!peutAttaquer()) {
            return false;
        }
        // Marquer le début du cooldown - L'attaque se lance toujours
        attackOnCooldown = true;
        // Logique d'attaque - vérifier s'il y a des ennemis touchés
        toucherEnnemis();
        // Démarrer le cooldown
        demarrerCooldown();
        // Retourne toujours true car l'attaque s'est lancée
        return true;
    }
    public void toucherEnnemis(){
        boolean acteursATouches = false;

        for (Acteur acteur : getEnv().getActeurs()) {
            // AJOUT : Empêcher le héros de s'attaquer lui-même
            if (acteur == this) {
                continue; // Passer au prochain acteur
            }
            tuerEnnemi(acteur);
        }
        }
    public void tuerEnnemi(Acteur acteur){

        double distanceX = Math.abs(getPosX() - acteur.getPosX());
        double distanceY = Math.abs(getPosY() - acteur.getPosY());
        double distance = Math.sqrt(distanceX * distanceX + distanceY * distanceY);

        if (distance <= range) {
            acteur.setPv(acteur.getPv() - degat);
            if (acteur.getPv() <= 0) {
                setEcu(ecu.get() + acteur.getEcu()); // a mettre dans les fonctions loot
                acteur.estMort();
            }
        }
    }



    private void demarrerCooldown() {
        Timeline cooldownTimer = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    this.attackOnCooldown = false;
                    System.out.println("Attaque dispo");
                })
        );
        cooldownTimer.setCycleCount(1);
        cooldownTimer.play();
    }

    @Override
    public void loot() {
        if(getPv() <= 0)
            setEcu(0);
    }

    public boolean estDansRange(int tuileX, int tuileY) {
        int heroX = (int) (getPosX() / ConfigurationJeu.TAILLE_TUILE);
        int heroY = (int) (getPosY() / ConfigurationJeu.TAILLE_TUILE);
        int range = getRange(); // en nombre de cases

        int distanceX = Math.abs(tuileX - heroX);
        int distanceY = Math.abs(tuileY - heroY);

        return distanceX <= range && distanceY <= range;
    }

    public void casserArbre(int nbreBuches, int x, int y) {
        Item planche = new Planche();

        // Casser le tronc
        for (int i = 0; i < nbreBuches; i++) {
            getInv().ajouterItem(planche, 1);
            getEnv().getTerrain().changerTuile(0, x, y - i); // 0 = vide
            System.out.println("+1 " + planche.getNom());
        }

        // Supprimer les feuilles
        int topY = y - nbreBuches;
        if (topY >= 0 && topY < getEnv().getTerrain().getHeight()) {
            // Sommet
            getEnv().getTerrain().changerTuile(0, x, topY);
            if (x > 0) getEnv().getTerrain().changerTuile(0, x - 1, topY);
            if (x < getEnv().getTerrain().getWidth() - 1) getEnv().getTerrain().changerTuile(0, x + 1, topY);

            // Couche du milieu
            if (topY + 1 < getEnv().getTerrain().getHeight()) {
                if (x > 0) getEnv().getTerrain().changerTuile(0, x - 1, topY + 1);
                if (x < getEnv().getTerrain().getWidth() - 1) getEnv().getTerrain().changerTuile(0, x + 1, topY + 1);
                if (x > 1) getEnv().getTerrain().changerTuile(0, x - 2, topY + 1);
                if (x < getEnv().getTerrain().getWidth() - 2) getEnv().getTerrain().changerTuile(0, x + 2, topY + 1);
            }
        }
    }


    public void casserBloc(ObservableList<Integer> terrain, int tuileX, int tuileY) {
        // Récupérer le type de bloc une seule fois
        int typeBloc = getEnv().getTerrain().getTableau().get(getEnv().getTerrain().getPos(tuileX, tuileY));

        // Vérifier que l'outil peut casser ce bloc (sécurité)
        Item outilEquipe = getInv().getItemEquipeSousFormeItem();
        if (!outilEquipe.peutCasser(typeBloc)) {
            System.out.println("Votre outil ne peut pas casser ce type de bloc !");
            return;
        }

        // Traitement spécial pour les arbres (bloc 5)
        if (typeBloc == 5) {
            casserArbre(getEnv().getTerrain().compterArbreAuDessus(tuileX, tuileY), tuileX, tuileY);
        } else {
            // Traitement normal pour les autres blocs
            casserBlocNormal(typeBloc, tuileX, tuileY);
        }
    }

    private void casserBlocNormal(int typeBloc, int tuileX, int tuileY) {
        // Créer l'item correspondant au bloc cassé selon le type
        Item itemRecolte;
        switch (typeBloc) {
            case 1: itemRecolte = new Terre(); break;
            case 2: itemRecolte = new Herbe(); break;
            case 3: itemRecolte = new Buisson(); break;
            default:itemRecolte = new Planche(); break;
        }

        // Ajouter l'item à l'inventaire
        getInv().ajouterItem(itemRecolte, 1);

        // Supprimer la tuile du terrain
        getEnv().getTerrain().changerTuile(0, tuileX, tuileY);

        // Messages informatifs
        System.out.println("+1 " + itemRecolte.getNom());
        int totalItem = getInv().compterItem(itemRecolte.getNom());
        System.out.println("Total " + itemRecolte.getNom() + " : " + totalItem);
    }
    public void placerBloc(int tuileX, int tuileY) {
        if (getEnv().estPositionOccupeeParActeur(tuileX, tuileY)) {
            System.out.println("Impossible de placer un bloc sur un acteur !");
        } else {
            int positionEquipe = getInv().getItemEquipe();

            if (positionEquipe != -1) {
                Item item = getInv().getListeditem().get(positionEquipe);
                int typeBloc = getEnv().getTerrain().getTableau().get(getEnv().getTerrain().getPos(tuileX, tuileY));

                // Vérification que l'item existe et peut être placé
                if (item != null && item.peutEtrePlaceSur(typeBloc)) { // ✅ Correction ici
                    // Placer le bloc sur le terrain
                    getEnv().getTerrain().changerTuile(item.getId(), tuileX, tuileY);
                    // controleur.getGestionMap().chargerTiles(env.getTerrain());

                    // Retirer un item de l'inventaire
                    getInv().retirerItem(positionEquipe, 1);
                }
            }
        }
    }

    public boolean consommerItem(Item itemEquipe) {
        if (itemEquipe instanceof Consommable) {
            Consommable consommable = (Consommable) itemEquipe;
            consommable.consommer(this);
            // Retirer l'item de l'inventaire
            int positionEquipe = inv.getItemEquipe();
            return true;
        }
        return false;
    }

    public void saciete(){
        compteurFaim++;
        if (compteurFaim >= INTERVALLE_FAIM) {
            compteurFaim = 0; // Reset du compteur

            if (getFaim() == 0) {
                setPv(getPv() - 1);
            } else {
                setFaim(getFaim() - 1);
            }
        }
        compteurRegen++;
        if (compteurRegen >= INTERVALLE_REGEN){
            compteurRegen = 0;
            if (faim > 150 && getPv() < 100){
                setPv(getPv()+1);
            }
        }
    }
    public void initialiserHero(){
        getInv().ajouterItem(new EpeeEnBois());
        getInv().ajouterItem(new PiocheBois());
        getInv().ajouterItem(new HacheBois());
        getInv().equiperItem(0);
    }
    public void restaurerFaim(int nutriment){
        faim += nutriment;
    }

    public void setEcu(int ecu) {
        this.ecu.set(ecu);
    }

    public Inventaire getInv() {
        return inv;
    }
    public int getRange() {
        return range;
    }

    public int getFaim() {
        return faim;
    }

    public void setFaim(int faim) {
        this.faim = faim;
    }

    public ArrayList<Boolean> getActions() {
        return actions;
    }

    public boolean verifAttaque(){
        Item itemEquipe = getInv().getItemEquipeSousFormeItem();
        if (itemEquipe == null) {
            return false;
        }
        return itemEquipe.getId() == 20 || itemEquipe.getId() == 21;
    }


    public int getQuantiteItem() {
        return quantiteItem;
    }

    public Item getSouris() {
        return souris;
    }

    public void setSouris(Item souris) {
        this.souris = souris;
    }

    public void setQuantiteItem(int quantiteItem) {
        this.quantiteItem = quantiteItem;
    }

    public boolean sourisVide() {
        return souris == null;
    }


    //click gauche echange l'item dans la souris avec l'item dans l'inventaire avec les quantite
    public void clickPrimaire(int index) {
        Item itemSouris = getSouris();
        int quantiteTemp = getQuantiteItem();

        Item item = getInv().getListeditem().get(index);

        IntegerProperty quantiteInv = getInv().getQuantite()[index];
        int quantiteIndex = quantiteInv.getValue();

        //si on appuie sur une case non null avec un item dans la souris
        if (itemSouris != null && item != null) {
            int idSouris = getSouris().getId();
            //si l'item dans la souris et l'item dans l'inventaire est le meme
            if (idSouris == item.getId()) {
                int maxStack = getInv().getListeditem().get(index).getStackMax();
                stackerItemDansInv(quantiteIndex, maxStack, quantiteInv);
            }
        } else {

            poserItemDansInv(index, quantiteIndex, item, quantiteInv, quantiteTemp, itemSouris);
        }
    }

    private void stackerItemDansInv(int quantiteIndex, int maxStack, IntegerProperty quantiteInv) {
        setSouris(null);
        //si en ajoutant la quantite de la souris dans l'inventaire, possibilité de dépasser la taille max
        if (( quantiteIndex + getQuantiteItem()) > maxStack) {
            setQuantiteItemEtInv(quantiteInv, maxStack,(getQuantiteItem() + quantiteIndex) - maxStack);
        } else {
            setQuantiteItemEtInv(quantiteInv, quantiteIndex + getQuantiteItem(), 0);
        }
    }

    private void poserItemDansInv(int index, int quantiteIndex, Item item, IntegerProperty quantiteInv, int quantiteTemp, Item itemTemp) {
        setQuantiteItem(quantiteIndex);
        setSouris(item);
        quantiteInv.set(quantiteTemp);
        getInv().getListeditem().set(index, itemTemp);
    }

    private void setQuantiteItemEtInv(IntegerProperty quantiteInv, int quantiteInvModif, int quantiteItemModif ) {
        quantiteInv.set(quantiteInvModif);
        setQuantiteItem(quantiteItemModif);
    }

    //click droit avec la souris vide pour prendre la moitier des item dans l'invnetaire et le mettre dans la souris
    public void clickSecondaireVide(int index) {
        IntegerProperty quantiteIndex = getInv().getQuantite()[index];

        Item item = getInv().getListeditem().get(index);

        if (sourisVide() && quantiteIndex.getValue() > 1 && item != null) {
            setSouris(item);
            setQuantiteItem((int) Math.floorDiv(quantiteIndex.getValue(), 2) + Math.floorMod(quantiteIndex.getValue(), 2));
            quantiteIndex.set(Math.floorDiv(quantiteIndex.getValue(), 2));
        } else if (quantiteIndex.getValue() == 1) {
            clickPrimaire(index);
        }
    }

    //click droit avec la souris qui contient des item pose 1 item dans l'inventaire
    public void clickSecondairePlein(int index) {
        ObservableList<Item> listItem = getInv().getListeditem();
        IntegerProperty quantiteInv = getInv().getQuantite()[index];


        if (!sourisVide()) {
            if (getQuantiteItem() == 1) {
                clickPrimaire(index);
            }
            plusd1item(index, listItem, quantiteInv);
        }
    }

    private void plusd1item(int index, ObservableList<Item> listItem, IntegerProperty quantiteInv) {
        if (listItem.get(index) == null) {
            listItem.set(index, getSouris());
            quantiteInv.setValue(1);
            setQuantiteItem(getQuantiteItem() - 1);
        } else {
            if (listItem.get(index) != null) {
                boolean memeItem = listItem.get(index).getId() == getSouris().getId();
                if (memeItem) {
                    quantiteInv.set(quantiteInv.getValue() + 1);
                    setQuantiteItem(getQuantiteItem() - 1);
                }
            }
        }
        if (getQuantiteItem() == 0) {
            setSouris(null);
        }
    }
}