package Laulanet.Projet_JFX;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import model.ClientDAO;

public class CreateClientController {
	
	@FXML
	private TextField txtField_nom;
	@FXML
	private TextField txtField_prenom;
	
	@FXML
	private DatePicker txtField_daten;
	@FXML
	private TextField txtField_categ;
	@FXML
	private TextField txtField_adresse;
	@FXML
	private TextField txtField_tel;
	@FXML
	private TextField txtField_email;
	
	@FXML
	private ToggleGroup genre;
	
	@FXML
	private ComboBox<String> combo_categorie;
	
	@FXML
	public void initialize() {
	    combo_categorie.getItems().addAll(
	        "Cadre",
	        "Ouvrier",
	        "Sans emploi"
	    );
	}

    @FXML
    private void retour() throws IOException {
        App.setRoot("primary");
    }
    
    @FXML
    private void creation_reussie() throws IOException {
        App.setRoot("client_cree");
    }
    
    @FXML
    private void insert_client_bouton() throws ClassNotFoundException, SQLException, IOException
    {
    	System.out.println("insertion du client");
    	String g = ((RadioButton) genre.getSelectedToggle()).getText();
    	int genre;
    	if(g.equals("Homme"))
    	{
    		genre=1;
    	}
    	else
    	{
    		genre=2;
    	}
    	Date dateSql = Date.valueOf(txtField_daten.getValue());
    	ClientDAO clientdao = new ClientDAO();
    	
    	clientdao.insert_client(txtField_nom.getText(), txtField_prenom.getText(), genre, dateSql, txtField_adresse.getText(), txtField_tel.getText(), txtField_email.getText(), combo_categorie.getSelectionModel().getSelectedItem());
    	
    	creation_reussie();
    }
}

