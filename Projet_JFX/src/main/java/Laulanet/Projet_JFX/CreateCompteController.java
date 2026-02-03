package Laulanet.Projet_JFX;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.ToggleGroup;
import model.CLIENT;
import model.ClientDAO;
import model.CourantDAO;
import model.EpargneDAO;

public class CreateCompteController {

    @FXML
    private ComboBox<CLIENT> combo_client; // ComboBox pour sélectionner un client existant

    @FXML
    private ToggleGroup typeCompte;
    
    @FXML
    private TextField txtField_decouvert;
    @FXML
    private Label lblDecouvert;

    @FXML
    private TextField txtField_taux;
    @FXML
    private Label lblTaux;

    @FXML
    private TextField txtField_solde;
    
    
    @FXML
    private TextField txtField_numero;
    
    @FXML
    private TextField txtField_cb;

    @FXML
    private ComboBox<String> combo_devise;

    @FXML
    private ComboBox<String> combo_categorie;

    @FXML
    public void initialize() throws ClassNotFoundException, SQLException {
        // Remplissage des devises
        combo_devise.getItems().addAll("Euro (€)", "Dollar ($)", "Yen (¥)");

        // Remplissage de la ComboBox client depuis la BDD
        ClientDAO clientDAO = new ClientDAO();
        combo_client.getItems().addAll(clientDAO.get_clients_noCompte());

        // Affichage Nom + Prénom dans le ComboBox
        combo_client.setCellFactory(lv -> new ListCell<CLIENT>() {
            @Override
            protected void updateItem(CLIENT item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNom() + " " + item.getPrenom());
            }
        });
        combo_client.setButtonCell(new ListCell<CLIENT>() {
            @Override
            protected void updateItem(CLIENT item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNom() + " " + item.getPrenom());
            }
        });
        
     // Cacher par défaut
        txtField_decouvert.setVisible(false);
        lblDecouvert.setVisible(false);
        txtField_taux.setVisible(false);
        lblTaux.setVisible(false);

        // Listener sur le ToggleGroup pour afficher le champ correspondant
        typeCompte.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle != null) {
                String selection = ((RadioButton) newToggle).getText();
                if (selection.equals("Courant")) {
                    txtField_decouvert.setVisible(true);
                    lblDecouvert.setVisible(true);
                    txtField_taux.setVisible(false);
                    lblTaux.setVisible(false);
                } else if (selection.equals("Épargne")) {
                    txtField_decouvert.setVisible(false);
                    lblDecouvert.setVisible(false);
                    txtField_taux.setVisible(true);
                    lblTaux.setVisible(true);
                }
            }
        });
    }

    @FXML
    private void retour() throws IOException {
        App.setRoot("primary");
    }

    @FXML
    private void creation_reussie() throws IOException {
        App.setRoot("compte_cree");
    }

    @FXML
    private void insert_compte_bouton() throws ClassNotFoundException, SQLException, IOException {

        CLIENT clientSelectionne = combo_client.getSelectionModel().getSelectedItem();
        if (clientSelectionne == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Aucun client sélectionné !");
            alert.showAndWait();
            return;
        }

        RadioButton rb = (RadioButton) typeCompte.getSelectedToggle();
        if (rb == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Aucun type sélectionné !");
            alert.showAndWait();
            return;
        }

        String g = rb.getText();


        if (g.equals("Courant")) {
            CourantDAO courantdao = new CourantDAO();
            courantdao.insert_courant(
            		txtField_numero.getText(),
            		Float.parseFloat(txtField_solde.getText()),
                    combo_devise.getPromptText(),
                    clientSelectionne.getId(),
                    Integer.parseInt(txtField_cb.getText()),
                    Integer.parseInt(txtField_decouvert.getText())
            );
        } else {
            EpargneDAO epargnedao = new EpargneDAO();
            epargnedao.insert_epargne(
                    txtField_numero.getText(),
                    Float.parseFloat(txtField_solde.getText()),
                    combo_devise.getPromptText(),
                    clientSelectionne.getId(),
                    Float.parseFloat(txtField_taux.getText())               
            );
        }

        creation_reussie();
    }
}
