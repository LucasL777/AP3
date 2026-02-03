package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CourantDAO {

    /* =========================
       INSERT
       ========================= */
    public void insert_courant(String numero,
                               float solde,
                               String devise,
                               int client,
                               int cb,
                               int decouvert)
            throws ClassNotFoundException, SQLException {

        Connection connection = ConnectionFactory.get();

        String sql = "INSERT INTO compte (numero, solde, devise, client, cb, decouvert)"
            + "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, numero);
        ps.setFloat(2, solde);
        ps.setString(3, devise);
        ps.setInt(4, client);
        ps.setInt(5, cb);
        ps.setInt(6, decouvert);

        ps.executeUpdate();
    }

    /* =========================
       SELECT (tous les comptes courants)
       ========================= */
    public ArrayList<COURANT> get_comptes_courants()
            throws ClassNotFoundException, SQLException {

        ArrayList<COURANT> comptes = new ArrayList<>();
        Connection connection = ConnectionFactory.get();

        String sql = "SELECT * FROM courant, client WHERE courant.client = client.id; ";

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

            COURANT courant = new COURANT(
                    rs.getString("numero"),
                    rs.getFloat("solde"),
                    rs.getString("devise"),
                    client,
                    rs.getInt("cb"),
                    rs.getInt("decouvert")
            );

            comptes.add(courant);
        }

        return comptes;
    }

    /* =========================
       UPDATE SOLDE
       ========================= */
    public void update_solde(String numero, float nouveauSolde)
            throws ClassNotFoundException, SQLException {

        Connection connection = ConnectionFactory.get();

        String sql = "UPDATE courant SET solde = ? WHERE numero = ?";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setFloat(1, nouveauSolde);
        ps.setString(2, numero);

        ps.executeUpdate();
    }

    /* =========================
       DELETE
       ========================= */
    public void delete_courant(String numero)
            throws ClassNotFoundException, SQLException {

        Connection connection = ConnectionFactory.get();

        String sql = "DELETE FROM courant WHERE numero = ?";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, numero);

        ps.executeUpdate();
    }
}
