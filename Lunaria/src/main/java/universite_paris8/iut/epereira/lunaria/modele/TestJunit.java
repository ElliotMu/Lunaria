package universite_paris8.iut.epereira.lunaria.modele;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import universite_paris8.iut.epereira.lunaria.modele.Craft.CraftHacheBoisFactory;
import universite_paris8.iut.epereira.lunaria.modele.Craft.CraftHachePierreFactory;
import universite_paris8.iut.epereira.lunaria.modele.Craft.CraftPiocheBoisFactory;
import universite_paris8.iut.epereira.lunaria.modele.Craft.CraftPiochePierreFactory;
import universite_paris8.iut.epereira.lunaria.modele.acteurs.Hero;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Pierre;
import universite_paris8.iut.epereira.lunaria.modele.items.Consommables.Planche;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;


public class TestJunit {

    CraftPiocheBoisFactory craftPiocheBois;
    CraftHacheBoisFactory craftHacheBois;
    CraftPiochePierreFactory craftPiochePierre;
    CraftHachePierreFactory craftHachePierre;

    @BeforeEach
    public void setUp() {
        Hero.getInstance().getInv().ajouterItem(new Planche(),10);
        Hero.getInstance().getInv().ajouterItem(new Pierre(),10);
        craftPiocheBois = new CraftPiocheBoisFactory();
        craftHacheBois = new CraftHacheBoisFactory();
        craftPiochePierre = new CraftPiochePierreFactory();
        craftHachePierre = new CraftHachePierreFactory();
    }

    @Test
    public final void CraftInitInventaireTest(){

        Inventaire inv = Hero.getInstance().getInv();
        assertTrue(inv.getListeditem().get(2).getId() == 3 );
        assertTrue(inv.getQuantite()[0].getValue() == 49);
        assertTrue(39 == inv.getQuantite()[1].getValue());

    }

    @Test
    public final void CraftCraftableTest(){
        assertFalse(craftHacheBois.craftable());
        assertFalse(craftHachePierre.craftable());
        assertFalse(craftPiocheBois.craftable());
        assertFalse(craftPiochePierre.craftable());

        Hero.getInstance().getInv().ajouterItem(new Planche(), 30);
        Hero.getInstance().getInv().ajouterItem(new Pierre(), 30);

        assertTrue(craftHacheBois.craftable());
        assertTrue(craftHachePierre.craftable());
        assertTrue(craftPiocheBois.craftable());
        assertTrue(craftPiochePierre.craftable());
    }

    @Test //test si le craft prend bien la quantite qu'il faut
    public final void CraftCraftingTest(){
        Hero.getInstance().getInv().ajouterItem(new Planche(), 54);
        Hero.getInstance().getInv().ajouterItem(new Pierre(), 54);

        Item item = craftHacheBois.crafting();

        assertTrue(item.getId() == craftHacheBois.creerResultat().getId());

        //verifie que 30 planche on étét pris et que les 64 pierre n'ont oas été toucher
        assertTrue(Hero.getInstance().getInv().getQuantite()[0].getValue() == 34);
        assertTrue(Hero.getInstance().getInv().getQuantite()[1].getValue() == 64);

        //remet les planche a 64
        Hero.getInstance().getInv().getQuantite()[0].setValue(64);

        Item item1 = craftHachePierre.crafting();

        assertTrue(item1.getId() == craftHachePierre.creerResultat().getId());

        //verifie que les quantite prise sont les bonnes
        assertTrue(Hero.getInstance().getInv().getQuantite()[0].getValue() == 54);
        assertTrue(Hero.getInstance().getInv().getQuantite()[1].getValue() == 34);


    }

    @Test //test si le craft supprime bien l'item si la quantite qu'il faut est égal a la quantite qu'on as
    public final void craftCraftingTest2(){

        //initialise les planche au bon nombre qu'il faut
        Hero.getInstance().getInv().getQuantite()[0].setValue(30);

        //on verifie que toute les planche sont partie et que l'inventaire est redevenue vide de planche
        craftHacheBois.crafting();
        assertTrue(Hero.getInstance().getInv().getQuantite()[0].getValue() == 0);
        assertTrue(Hero.getInstance().getInv().getListeditem().get(0) == null);

        //renitialise pour faire le teste avec une hache en pierre
        Hero.getInstance().getInv().getListeditem().set(0,new Planche());
        Hero.getInstance().getInv().getQuantite()[0].setValue(10);

        Hero.getInstance().getInv().getQuantite()[1].set(30);

        craftHachePierre.crafting();

        //on verifie que chaque materiaux sont partie
        assertTrue(Hero.getInstance().getInv().getListeditem().get(0) == null );
        assertTrue(Hero.getInstance().getInv().getQuantite()[0].getValue() == 0);

        assertTrue(Hero.getInstance().getInv().getListeditem().get(1) == null);
        assertTrue(Hero.getInstance().getInv().getQuantite()[1].getValue() == 0);

    }


    @Test //test le craft peut prendre tout les items qu'il faut, meme si ils sont éparpiller dans l'inventaire
    public final void craftCrafatingTest3(){

        Hero.getInstance().getInv().getListeditem().set(5,new Planche());
        Hero.getInstance().getInv().getQuantite()[5].setValue(10);

        Hero.getInstance().getInv().getListeditem().set(7, new Planche());
        Hero.getInstance().getInv().getQuantite()[7].setValue(20);


        craftHacheBois.crafting();

        assertTrue(Hero.getInstance().getInv().getListeditem().get(0) == null);
        assertTrue(Hero.getInstance().getInv().getListeditem().get(5) == null);
        assertTrue(Hero.getInstance().getInv().getListeditem().get(7).getId() == craftHacheBois.creerResultat().getId());

        assertTrue(Hero.getInstance().getInv().getQuantite()[0].getValue() == 0);
        assertTrue(Hero.getInstance().getInv().getQuantite()[5].getValue() == 0);
        assertTrue(Hero.getInstance().getInv().getQuantite()[7].getValue() == 10);

    }

}
