package universite_paris8.iut.epereira.lunaria.vue;

import javafx.scene.image.Image;
import universite_paris8.iut.epereira.lunaria.modele.Item;

public class LoadImage {


       private static Image imageVide = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/Vide.png"));
       private static Image imageTerre = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/Terre.png"));
       private static Image imageHerbe = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/Herbe.png"));
       private static Image imageBuisson = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/Buisson.png"));
       private static Image imageMur = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/MurEnPierre.png"));
       private static Image imageBois = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/FondEnBois.png"));
       private static Image imagePlanche = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/Planche.png"));
       private static Image imagePiocheEnBois = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/PiocheEnBois.png"));
       private static Image imageHacheEnBois = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/HacheEnBois.png"));
       private static Image imageEpeeEnBois = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/EpeeEnBois.png"));
       private static Image imageViandeMouton = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/ViandeMouton.png"));
       private static Image imageFeuille = new Image(LoadImage.class.getResourceAsStream("/universite_paris8/iut/epereira/lunaria/DossierMap/Feuille.png"));


    public static Image selectImage(int id) {
        Image sprite;
            switch (id) {
                case 1:
                    sprite = imageTerre;
                    break;
                case 2:
                    sprite = imageHerbe;
                    break;

                case 3:
                    sprite = imageBuisson;
                    break;

                case 4:
                    sprite = imageMur;
                    break;

                case 5:
                    sprite = imageBois;
                    break;
                case 7:
                    sprite = imageFeuille;
                    break;
                case 15:
                    sprite = imagePlanche;
                    break;
                case 21:
                    sprite = imageEpeeEnBois;
                    break;

                case 30:
                    sprite = imageHacheEnBois;
                    break;

                case 31:
                    sprite = imagePiocheEnBois;
                    break;

                case 40:
                    sprite = imageViandeMouton;
                    break;

                default:
                    sprite = imageVide;
                    break;
            }
        return sprite;
    }
}
