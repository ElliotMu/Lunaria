package universite_paris8.iut.epereira.lunaria.vue;

import javafx.collections.ListChangeListener;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import universite_paris8.iut.epereira.lunaria.modele.ConfigurationJeu;
import javafx.scene.layout.GridPane;

public class ObsTerrain implements ListChangeListener<Integer> {

    private final GridPane grilleAffichage;

    private final int width;

    public ObsTerrain(GridPane grilleAffichage, int width) {
        this.grilleAffichage = grilleAffichage;
        this.width = width;
    }

    @Override
    public void onChanged(Change<? extends Integer> change) {
        while (change.next()) {
            for (int i = change.getFrom(); i < change.getTo(); i++) {
                updateTuile(i, change.getList().get(i));

            }
        }
    }
    public void updateTuile(int index, int type) {
        Image sprite = LoadImage.selectImage(type);

        ImageView imageView = new ImageView(sprite);
        imageView.setFitWidth(ConfigurationJeu.TAILLE_TUILE);
        imageView.setFitHeight(ConfigurationJeu.TAILLE_TUILE);

        int x = index % width;
        int y = index / width;

        // Supprimer l'ancienne tuile s'il y en a une
        grilleAffichage.getChildren().removeIf(node ->
                GridPane.getColumnIndex(node) != null &&
                        GridPane.getRowIndex(node) != null &&
                        GridPane.getColumnIndex(node) == x &&
                        GridPane.getRowIndex(node) == y
        );
        grilleAffichage.add(imageView, x, y);
    }
}

