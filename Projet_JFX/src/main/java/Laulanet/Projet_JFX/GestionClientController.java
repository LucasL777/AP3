package Laulanet.Projet_JFX;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.CLIENT;
import model.COMPTE;
import model.ClientDAO;

public class GestionClientController {
	@FXML
	private TableView<CLIENT> TableView1;
	
	@FXML 
	private TextField txtRecherche;

	public void initialize() throws ClassNotFoundException, SQLException {
		System.out.println("Lancement de ma vue 1");
	
		
		TableColumn<CLIENT, Integer> colid = new TableColumn<>("id");
		colid.setCellValueFactory(new PropertyValueFactory<>("id"));
		TableColumn<CLIENT, String> colnom = new TableColumn<>("nom");
		colnom.setCellValueFactory(new PropertyValueFactory<>("nom"));
		TableColumn<CLIENT, String> colprenom = new TableColumn<>("prenom");
		colprenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
		TableColumn<CLIENT, Integer> colgenre = new TableColumn<>("genre");
		colgenre.setCellValueFactory(new PropertyValueFactory<>("genre"));
		TableColumn<CLIENT, Date> coldateN = new TableColumn<>("dateN");
		coldateN.setCellValueFactory(new PropertyValueFactory<>("dateN"));
		TableColumn<CLIENT, String> colcategorie = new TableColumn<>("categorie");
		colcategorie.setCellValueFactory(new PropertyValueFactory<>("categorie"));
		TableColumn<CLIENT, String> coladresse = new TableColumn<>("adresse");
		coladresse.setCellValueFactory(new PropertyValueFactory<>("adresse"));
		TableColumn<CLIENT, String> coltel = new TableColumn<>("tel");
		coltel.setCellValueFactory(new PropertyValueFactory<>("tel"));
		TableColumn<CLIENT, String> colemail = new TableColumn<>("email");
		colemail.setCellValueFactory(new PropertyValueFactory<>("email"));
		
		TableView1.getColumns().addAll(colid,colnom,colprenom,colgenre,coldateN,colcategorie,coladresse,coltel,colemail);
		TableView1.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		
		ClientDAO clientDAO= new ClientDAO();
		ObservableList<CLIENT> donnees= FXCollections.observableArrayList(clientDAO.get_clients_noCompte());
		
		   // ✅ RECHERCHE
	    FilteredList<CLIENT> filtered = new FilteredList<>(donnees, c -> true);

	    txtRecherche.textProperty().addListener((obs, oldV, newV) -> {
	        String s = (newV == null) ? "" : newV.toLowerCase().trim();

	        filtered.setPredicate(c -> {
	            if (s.isEmpty()) return true;
	            return String.valueOf(c.getId()).contains(s)
	                || (c.getNom() != null && c.getNom().toLowerCase().contains(s))
	                || (c.getPrenom() != null && c.getPrenom().toLowerCase().contains(s))
	                || String.valueOf(c.getGenre()).contains(s)
	                || (c.getDateN() != null && c.getDateN().toString().contains(s))
	                || (c.getCategorie() != null && c.getCategorie().toLowerCase().contains(s))
	                || (c.getAdresse() != null && c.getAdresse().toLowerCase().contains(s))
	                || (c.getTel() != null && c.getTel().toLowerCase().contains(s))
	                || (c.getEmail() != null && c.getEmail().toLowerCase().contains(s));
	        });
	    });

	    // ✅ TRI (si tu cliques sur les colonnes)
	    SortedList<CLIENT> sorted = new SortedList<>(filtered);
	    sorted.comparatorProperty().bind(TableView1.comparatorProperty());

	    TableView1.setItems(sorted);
	}
	
    @FXML
    private void modif_client_bouton()  {
    	CLIENT c = TableView1.getSelectionModel().getSelectedItem();
    	System.out.println(c.getId()+" - "+c.getNom());
    }
    
    @FXML
    private void retour() throws IOException  {
        App.setRoot("primary");
    }
}
