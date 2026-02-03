package model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class ClientDAO {

	public void insert_client(String nom, String prenom, int genre, Date dateN, String adresse, String tel,
			String email, String categorie) throws ClassNotFoundException, SQLException
	{
		Connection connection;
		connection=ConnectionFactory.get();
		String sql = "INSERT INTO client (nom, prenom, genre, date, adresse, tel, email, categorie) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		PreparedStatement ps = connection.prepareStatement(sql);
		ps.setString(1, nom);
		ps.setString(2, prenom);
		ps.setInt(3, genre);
		ps.setDate(4, dateN);
		ps.setString(5, categorie);
		ps.setString(6, adresse);
		ps.setString(7, tel);
		ps.setString(8, email);
		ps.executeUpdate();
	}

	public ArrayList<CLIENT> get_clients_noCompte() throws ClassNotFoundException, SQLException {

		ArrayList<CLIENT> clients = new ArrayList<>();
		Connection connection;
		connection=ConnectionFactory.get();

		String sql = "SELECT id, nom, prenom, genre, date, categorie, adresse, tel, email "
				+ "FROM client";

		PreparedStatement ps = connection.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();

		while (rs.next()) {

			CLIENT c = new CLIENT(
					rs.getInt("id"),
					rs.getString("nom"),
					rs.getString("prenom"),
					rs.getInt("genre"),
					rs.getDate("date"),
					rs.getString("categorie"),
					rs.getString("adresse"),
					rs.getString("tel"),
					rs.getString("email"), null
					);

			clients.add(c);
		}

		return clients;
	}
}
