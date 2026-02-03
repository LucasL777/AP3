package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
	private static final String BDD = "td_banque";
	private static final String URL = "jdbc:mysql://localhost:3360/" + BDD + "?useUnicode=true&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci&serverTimezone=UTC";
	private static final String USER = "root";
	private static final String PASS = "";
	
	public static Connection get() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.jdbc.Driver");
		return DriverManager.getConnection(URL,USER,PASS);
	}

}
