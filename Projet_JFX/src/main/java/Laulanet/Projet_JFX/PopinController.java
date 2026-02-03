package Laulanet.Projet_JFX;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class PopinController {

    @FXML
    private Label lblMessage; // Le label de confirmation

    @FXML
    private Button btnRetour; // Le bouton retour

    /**
     * Méthode appelée lorsque l'utilisateur clique sur "Retour au menu".
     * Elle charge la vue principale (ou une autre vue cible).
     */
    @FXML
    private void retourAuMenu() throws IOException {
        // Ici on change la scène pour revenir au menu principal
        App.setRoot("primary"); // Remplace "primary" par le nom de ton FXML cible
    }

    /**
     * Optionnel : ajouter une méthode pour personnaliser le message.
     */
    public void setMessage(String message) {
        lblMessage.setText(message);
    }
}
