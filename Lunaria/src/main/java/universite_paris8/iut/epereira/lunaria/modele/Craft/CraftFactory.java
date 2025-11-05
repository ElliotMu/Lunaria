package universite_paris8.iut.epereira.lunaria.modele.Craft;

import javafx.beans.property.IntegerProperty;
import universite_paris8.iut.epereira.lunaria.modele.Craft.OutilsFactory.OutilsFactory;
import universite_paris8.iut.epereira.lunaria.modele.Inventaire;
import universite_paris8.iut.epereira.lunaria.modele.Item;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.BlocFactory.BlocFactory;


import java.util.ArrayList;

public abstract class CraftFactory {

    private ArrayList<Item> recette;
    private ArrayList<Integer> quantite;
    private Item resultat;
    private OutilsFactory outilsFactory;

    public CraftFactory( OutilsFactory outilsFactory) {
        this.outilsFactory = outilsFactory;
        recette = new ArrayList<>();
        quantite = new ArrayList<>();
    }
    public abstract Item creerResultat();

    public void addItem(Item item, int quantite) {
        recette.add(item);
        this.quantite.add(quantite);
    }



    //regarde si le hero as tout les ingrédiant pour craft l'item
    public boolean craftable(){
        boolean quit = true;
        boolean craftable = true;
        for(int j = 0; j< recette.size() && craftable;j++){
            //
            craftable = ingredientNessecaire(j, craftable);
        }
        return craftable;
    }


    private boolean ingredientNessecaire(int j, boolean craftable) {
        int quantiteNecessaire = quantite.get(j);
        Inventaire invHero = Hero.getInstance().getInv();
        for(int i = 0; i < invHero.getTaille(); i++){
            Item item = invHero.getListeditem().get(i);
            if(item != null){
                if(item.getId() == recette.get(j).getId()){
                    quantiteNecessaire -= invHero.getQuantite()[i].getValue();
                }
            }
        }
        //si apres avoir parcourus tout l'inventaire, il manque des ressource, alors return false
        if(quantiteNecessaire > 0){
            craftable = false;
        }
        return craftable;
    }


    public Item crafting(){
        if(craftable()){
            //parcours de la liste d item de la recette
            for(int j = 0; j < recette.size(); j++){
                crafterItem(j);
            }
            return resultat; //return l'item crafté
        }
        return null;
    }


    private void crafterItem(int j) {
        int quantiteAPrendre = quantite.get(j);
        //parcours de la liste d item dans l inventaire
        Inventaire inventaireHero = Hero.getInstance().getInv();
        for (int i = 0; i < inventaireHero.getTaille() && quantiteAPrendre > 0; i++){
            if(inventaireHero.getListeditem().get(i) != null){
                quantiteAPrendre = enleverQuantiteDansInv(j, inventaireHero, i, quantiteAPrendre);
            }
        }
    }


    private int enleverQuantiteDansInv(int j, Inventaire inventaireHero, int i, int quantiteAPrendre) {
        //recherche la meme id de ressource dans l inventaire
        if(inventaireHero.getListeditem().get(i).getId() == recette.get(j).getId()){
            //si la quantité dans l inventaire est supérieur a la quantite demander
            //alors enlever la quantite a l inventaire
            IntegerProperty quantiteInvHero = inventaireHero.getQuantite()[i];
            if(quantiteAPrendre < quantiteInvHero.getValue()){
                quantiteInvHero.set(quantiteInvHero.getValue() - quantiteAPrendre);
                quantiteAPrendre = 0;
            }
            //si la quantite est moindre ou égal
            //alors supprimer de l'inventaire,
            //réduit la quantite necessaire apres avoir 'pris' ce qu'il y as dans l'inventaire
            //et continuer la recherche
            if(quantiteInvHero.getValue() <= quantiteAPrendre){
                quantiteAPrendre -= quantiteInvHero.getValue();
                quantiteInvHero.setValue(0);
                inventaireHero.getListeditem().set(i,null);
            }
        }
        return quantiteAPrendre;
    }

    public OutilsFactory getOutilsFactory() {
        return outilsFactory;
    }

}

