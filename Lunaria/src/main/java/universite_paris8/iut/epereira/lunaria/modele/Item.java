package universite_paris8.iut.epereira.lunaria.modele;

public abstract class Item {
    protected String nom;
    protected String description;
    protected int id;
    protected boolean estStackable;
    protected int stackMax;
    protected boolean equipe;

    public Item(String nom, String description, int id) {
        this.nom = nom;
        this.description = description;
        this.id = id;
        this.estStackable = true;
        this.stackMax = 64;
        this.equipe = false;
    }
    public abstract void utiliser(int tuileX, int tuileY);

    // Méthodes dispatch - chaque item redéfinit seulement ce qu'il sait faire
    public boolean peutCasser(int typeBloc) { return false; }
    public boolean peutEtrePlaceSur(int typeBloc) { return false; }
    public int getValeurNutritive() { return 0; }

    public boolean isEstStackable() {
        return estStackable;
    }

    public int getStackMax() {
        return stackMax;
    }

    public boolean estEquipe() {
        return equipe;
    }

    public void setEquipe(boolean equipe) {
        this.equipe = equipe;
    }

    // Getters basiques
    public String getNom() { return nom; }
    public int getId() { return id; }
}