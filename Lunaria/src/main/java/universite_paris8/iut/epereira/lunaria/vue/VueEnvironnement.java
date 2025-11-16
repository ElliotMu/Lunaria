package universite_paris8.iut.epereira.lunaria.vue;

import javafx.scene.image.Image;
import universite_paris8.iut.epereira.lunaria.controleur.Controleur;
import universite_paris8.iut.epereira.lunaria.modele.Environement;

public class VueEnvironnement {
    private final Controleur controleur;

    //images du background

    private final Image imageJour=new Image(getClass().getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/BackgroundJour.png"));
    private final Image imagenuit=new Image(getClass().getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/Background.png"));

    public VueEnvironnement(Controleur controleur){
        this.controleur=controleur;
    }

    public void setBackground(){
        if (Environement.getInstanceof().getEtatJour().getValue())
            controleur.getBackground().setImage(imageJour);
        else
            controleur.getBackground().setImage(imagenuit);
    }
}
