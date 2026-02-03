package Laulanet.Projet_JFX;


import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import model.CLIENT;

public class PrimaryController {

    @FXML
    private void Create_client_bouton() throws IOException {
        App.setRoot("ViewCreateClient");
    }
    
    @FXML
    private void Gestion_client_bouton() throws IOException {
        App.setRoot("ViewGestionClient");
    }
    
    @FXML
    private void Create_compte_bouton() throws IOException {
        App.setRoot("ViewCreateCompte");
    }
    
    @FXML
    private void Gestion_compte_bouton() throws IOException {
        App.setRoot("ViewGestionCompte");
    }
    
	
    
    
}

