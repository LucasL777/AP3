package Laulanet.Projet_JFX;

import java.io.IOException;
import java.sql.SQLException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.COMPTE;
import model.COURANT;
import model.EPARGNE;
import model.CourantDAO;
import model.EpargneDAO;

public class GestionCompteController {

    @FXML
    private TableView<COMPTE> TableView1;

    @FXML
    private TextField txtRecherche;

    public void initialize() throws ClassNotFoundException, SQLException {

        System.out.println("Lancement de la vue gestion compte");

        /* =========================
           COLONNES
           ========================= */
        TableView1.getColumns().clear();

        TableColumn<COMPTE, Integer> colNumero =
                new TableColumn<>("Numéro");
        colNumero.setCellValueFactory(
                new PropertyValueFactory<>("numero"));

        TableColumn<COMPTE, Float> colSolde =
                new TableColumn<>("Solde");
        colSolde.setCellValueFactory(
                new PropertyValueFactory<>("solde"));

        TableColumn<COMPTE, String> colDevise =
                new TableColumn<>("Devise");
        colDevise.setCellValueFactory(
                new PropertyValueFactory<>("devise"));

        TableColumn<COMPTE, String> colClient =
                new TableColumn<>("Client");
        colClient.setCellValueFactory(
                new PropertyValueFactory<>("clientNomComplet"));

        TableColumn<COMPTE, String> colType =
                new TableColumn<>("Type");
        colType.setCellValueFactory(
                new PropertyValueFactory<>("typeCompte"));

        TableView1.getColumns().addAll(
                colNumero, colSolde, colDevise, colClient, colType);

        TableView1.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY);

        /* =========================
           DONNÉES
           ========================= */
        ObservableList<COMPTE> donnees =
                FXCollections.observableArrayList();

        CourantDAO courantDAO = new CourantDAO();
        EpargneDAO epargneDAO = new EpargneDAO();

        donnees.addAll(courantDAO.get_comptes_courants());
        donnees.addAll(epargneDAO.get_comptes_epargne());

        /* =========================
           RECHERCHE
           ========================= */
        FilteredList<COMPTE> filtered =
                new FilteredList<>(donnees, c -> true);

        txtRecherche.textProperty().addListener(
                (obs, oldV, newV) -> {

            String s = (newV == null)
                    ? ""
                    : newV.toLowerCase().trim();

            filtered.setPredicate(c -> {
                if (s.isEmpty()) return true;

                return String.valueOf(c.getNumero()).contains(s)
                        || String.valueOf(c.getSolde()).contains(s)
                        || (c.getDevise() != null
                            && c.getDevise().toLowerCase().contains(s))
                        || (c.getTitulaire() != null
                            && c.getTitulaire().getNom().toLowerCase().contains(s))
                        || (c.getTitulaire() != null
                            && c.getTitulaire().getPrenom().toLowerCase().contains(s))
                        || c.getTypeCompte().toLowerCase().contains(s);
            });
        });

        /* =========================
           TRI
           ========================= */
        SortedList<COMPTE> sorted =
                new SortedList<>(filtered);

        sorted.comparatorProperty().bind(
                TableView1.comparatorProperty());

        TableView1.setItems(sorted);
    }

    /* =========================
       MODIFIER
       ========================= */
    @FXML
    private void modif_compte_bouton() {

        COMPTE c =
                TableView1.getSelectionModel()
                          .getSelectedItem();

        if (c == null) return;

        if (c instanceof COURANT) {
            System.out.println(
                    "Modification compte COURANT : "
                    + c.getNumero());
        } else if (c instanceof EPARGNE) {
            System.out.println(
                    "Modification compte EPARGNE : "
                    + c.getNumero());
        }
    }

    /* =========================
       RETOUR
       ========================= */
    @FXML
    private void retour() throws IOException {
        App.setRoot("primary");
    }
}
