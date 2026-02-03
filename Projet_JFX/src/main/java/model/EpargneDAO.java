package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EpargneDAO {

    /* =========================
       INSERT
       ========================= */
    public void insert_epargne(String numero,
                               float solde,
                               String devise,
                               int id_client,
                               float taux)
            throws ClassNotFoundException, SQLException {

        Connection connection = ConnectionFactory.get();

        String sql = "INSERT INTO epargne (numero, solde, devise, client, taux) "
                   + "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, numero);
        ps.setFloat(2, solde);
        ps.setString(3, devise);
        ps.setInt(4, id_client);
        ps.setFloat(5, taux);

        ps.executeUpdate();
    }

    /* =========================
       SELECT (tous les comptes épargne)
       ========================= */
    public ArrayList<EPARGNE> get_comptes_epargne()
            throws ClassNotFoundException, SQLException {

        ArrayList<EPARGNE> comptes = new ArrayList<>();
        Connection connection = ConnectionFactory.get();

        String sql = "SELECT * FROM epargne, client "
                   + "WHERE epargne.client = client.id;";

        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            CLIENT client = new CLIENT(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getInt("genre"),
                    rs.getDate("date"),
                    rs.getString("categorie"),
                    rs.getString("adresse"),
                    rs.getString("tel"),
                    rs.getString("email"),
                    null
            );

            EPARGNE epargne = new EPARGNE(
                    rs.getString("numero"),
                    rs.getFloat("solde"),
                    rs.getString("devise"),
                    client,
                    rs.getFloat("taux")
            );

            comptes.add(epargne);
        }

        return comptes;
    }

    /* =========================
       UPDATE SOLDE
       ========================= */
    public void update_solde(int numero, float nouveauSolde)
            throws ClassNotFoundException, SQLException {

        Connection connection = ConnectionFactory.get();

        String sql = "UPDATE epargne SET solde = ? WHERE numero = ?";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setFloat(1, nouveauSolde);
        ps.setInt(2, numero);

        ps.executeUpdate();
    }

    /* =========================
       UPDATE TAUX
       ========================= */
    public void update_taux(String numero, float nouveauTaux)
            throws ClassNotFoundException, SQLException {

        Connection connection = ConnectionFactory.get();

        String sql = "UPDATE epargne SET taux = ? WHERE numero = ?";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setFloat(1, nouveauTaux);
        ps.setString(2, numero);

        ps.executeUpdate();
    }

    /* =========================
       DELETE
       ========================= */
    public void delete_epargne(String numero)
            throws ClassNotFoundException, SQLException {

        Connection connection = ConnectionFactory.get();

        String sql = "DELETE FROM epargne WHERE numero = ?";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, numero);

        ps.executeUpdate();
    }
}
