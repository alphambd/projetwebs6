package com.example.projetweb;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import jakarta.servlet.ServletContext;

public class ParamBD {
	protected static String bdUrl;
	protected static String bdLogin;
	protected static String bdPassword;
	
	protected static String errMessage;
	
	protected static ArrayList<Groupe> listeGroupes;
	
	public static void init(ServletContext context) {
		try {
			Class.forName(context.getInitParameter("JDBC_DRIVER"));
			bdUrl = context.getInitParameter("JDBC_URL");
			bdLogin = context.getInitParameter("JDBC_LOGIN");
			bdPassword = context.getInitParameter("JDBC_PASSWORD");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		//testRentreeDonnees();
	}
	
	public static Connection connecterBDD() throws SQLException {
		Connection connexion = DriverManager.getConnection(bdUrl, bdLogin, bdPassword);
		return connexion;
	}
	
	public void testRentreeDonnees() throws SQLException {
		Connection connexion = connecterBDD();
		String sql = "INSERT INTO User "
				+ "VALUES (NULL, 'Nathan', 'THIERY', 'Nath', 'Yooooo', 'SuperAdmin')"
				+ ";";
		Statement st = connexion.createStatement();
		int i = st.executeUpdate(sql);
		System.out.println(i); // affiche 3 si tout va bien
		st.close();
		connexion.close();
	}
	
	// Authentifier l'utilisateur avec email et son mot de passe
	public static int authentifier(String email, String mdp) throws IOException, FileNotFoundException{
		int idu = -1;
		try {
			Connection c = connecterBDD();
			String sql = "SELECT ID, Email "
					+ "FROM Users "
					+ "WHERE Email = ? "
					+ "AND Mdp = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setString(1, email);
			pst.setString(2, mdp);
			
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				idu = rs.getInt("ID");
			}	
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		if(idu == -1) {
			System.out.println("Aucun utilisateur correspondant.");
		}
		else {
			System.out.println("Utilisateur trouvé.");
		}
		return idu;
	}
	
	//public Utilisateur(String n, String pn, String ps, String r, String pass) {
	public static boolean userExists(String nom, String prenom, String email, String mdp) {
		boolean userTrouve = false;
		try {
			Connection c = connecterBDD();
			String sql = "SELECT * FROM users "
					+ "WHERE Nom = ? AND Prenom = ? AND Email = ? AND Mdp = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setString(1, nom);
			pst.setString(2, prenom);
			pst.setString(3, email);
			pst.setString(4, mdp);
			
			ResultSet rs = pst.executeQuery();
			
			userTrouve = rs.next();
			
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return userTrouve;
	}
	
	public static boolean groupeExists(String nom) throws FileNotFoundException, IOException {
		boolean groupeTrouve = false;
		try {
			Connection c = connecterBDD();
			String sql = "SELECT * FROM Groupes "
					+ "WHERE ID = ? AND Nom = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setInt(1, getGroupeId(nom));
			pst.setString(2, nom);
			
			ResultSet rs = pst.executeQuery();
			
			groupeTrouve = rs.next();
			
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return groupeTrouve;
	}
	
	public static boolean documentExists(String nom, String groupe) {
		boolean userTrouve = false;
		/*try {
			Connection c = connecterBDD();
			String sql = "SELECT * FROM users "
					+ "WHERE Nom = ? AND Prenom = ? AND Email = ? AND Mdp = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setString(1, nom);
			pst.setString(2, prenom);
			pst.setString(3, email);
			pst.setString(4, mdp);
			
			ResultSet rs = pst.executeQuery();
			
			userTrouve = rs.next();
			
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}*/
		return userTrouve;
	}
	
	public static Utilisateur ajouterUtilisateur(String nom, String prenom, String email, String mdp) {		
		int rowsAffected = 0;
		if(userExists(nom, prenom, email, mdp)){
			errMessage = "Informations déjà existantes !";
			return null;
		}
		else {
			try {
				Connection c = connecterBDD();
				String sql = "INSERT INTO Users (Nom, Prenom, email, Mdp) "
							 +"VALUES(?, ?, ?, ?);";
				
				PreparedStatement pst = c.prepareStatement(sql);
				pst.setString(1, nom); 
				pst.setString(2, prenom);
				pst.setString(3, email);
				pst.setString(4, mdp);
				
				rowsAffected = pst.executeUpdate();
	
				pst.close();
				c.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}	
		}
		if(rowsAffected > 0) {
			System.out.println("Succès de l'inscription de l'utilisateur.");
			return new Utilisateur(nom, prenom, email, mdp);
		}
		else {
			System.out.println("Echèc de l'inscription de l'utilisateur");
			errMessage = "Les informations saisies sont incorrectes !";
			return null;
		}
	}
	
	
	public static String getPrenomByEmail(String email) throws IOException, FileNotFoundException{
		String prenom = "";
		try {
			Connection c = connecterBDD();
			String sql = "SELECT ID, Prenom "
					+ "FROM Users "
					+ "WHERE Email = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setString(1, email);
			
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				prenom= rs.getString("Prenom");
			}	
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		if(prenom == "") {
			System.out.println("Aucun utilisateur correspondant à cet email.");
		}
		else {
			System.out.println("Utilisateur trouvé.");
		}
		return prenom;
	}
	
	public static int getGroupeId(String nom) throws IOException, FileNotFoundException{
		int idg = -1;
		try {
			Connection c = connecterBDD();
			String sql = "SELECT ID "
					+ "FROM Groupes "
					+ "WHERE Nom = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setString(1, nom);
			
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				idg = rs.getInt("ID");
			}	
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		if(idg == -1) {
			System.out.println("Aucun utilisateur correspondant à cet email.");
		}
		else {
			System.out.println("Utilisateur trouvé.");
		}
		return idg;
	}
	
	public static Document ajouterDocument(String nom, String groupe) throws IOException, FileNotFoundException {		
		int rowsAffected = 0;
		if(documentExists(nom, groupe)){
			errMessage = "Document déjà existants !";
			return null;
		}
		else {
			try {
				Connection c = connecterBDD();
				String sql = "INSERT INTO Documents (Nom, GroupeID) "
							 +"VALUES(?, ?);";
				
				PreparedStatement pst = c.prepareStatement(sql);
				pst.setString(1, nom); 
				pst.setInt(2, getGroupeId(nom));
				
				rowsAffected = pst.executeUpdate();
	
				pst.close();
				c.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}	
		}
		if(rowsAffected > 0) {
			System.out.println("Succès de l'inscription de l'utilisateur.");
			return new Document(nom, groupe);
		}
		else {
			System.out.println("Echèc de l'inscription de l'utilisateur");
			errMessage = "Les informations saisies sont incorrectes !";
			return null;
		}
	}
	
	
	public static void ajouterGroupe(String nom) throws IOException, FileNotFoundException {		
		int rowsAffected = 0;
		if(groupeExists(nom)){
			return;
		}
		else {
			try {
				Connection c = connecterBDD();
				String sql = "INSERT INTO Groupes (Nom) "
							 +"VALUES(?);";
				
				PreparedStatement pst = c.prepareStatement(sql);
				pst.setString(1, nom); 
				
				rowsAffected = pst.executeUpdate();
	
				pst.close();
				c.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}	
		}
		if(rowsAffected > 0) {
			System.out.println("Succès de l'ajout du groupe.");
		}
		else {
			System.out.println("Echèc de l'ajout du groupe.");
		}
	}
	
	public static void chargerGroupes() throws IOException {	
		listeGroupes = new ArrayList<>();
		try {
			Connection c = connecterBDD();
			String sql = "SELECT ID, Nom "
					+ "FROM Groupes;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			ResultSet rs = pst.executeQuery();
			
			int id;
			String nom;
			
			while(rs.next()) {
				 id = rs.getInt("ID"); 
				 nom = rs.getString("Nom");
				 listeGroupes.add(new Groupe(id, nom));
			}
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		// afficher un message du résultat
		String res = !listeGroupes.isEmpty() ? "Liste de groupes chargée avec succés : "+listeGroupes.size() : "La liste de groupes est vide!";
		System.out.println(res);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	// Renvoie l'ID associée au Groupe d'utilisateur qui à été créé. 
	public void creerGroupeUsers(int idPrincipalUser, int PincipalUserGroupNumber, int[] idsSecondaryUsers) {
		try(Connection connexion = connecterBDD()){
			String sql = "INSERT INTO UserGroup "
					+ "VALUES (NULL, ?, ?, ?)"
					+";";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				for(int id : idsSecondaryUsers){
					ps.setInt(0, idPrincipalUser);
					ps.setInt(1, PincipalUserGroupNumber);
					ps.setInt(2, id);
					ps.executeUpdate();
				}
				ps.close();
			} catch(SQLException e) {
				System.out.println("Err lors de la préparation du statement dans creerGroupeUsers : " + e.getMessage());
			}
			connexion.close();
		}catch(SQLException e) {
			System.out.println("Erreur lors de la connection à la BDD depuis creerGroupeUsers : " + e.getMessage());
		}
	}
	
	
	public int getUserID(String nom, String prenom, String mdp) {
		try(Connection connexion = connecterBDD()){
			String sql = "SELECT ID FROM User "
					+ "WHERE Nom = ? AND Prenom = ? AND Mdp = ?;";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				ps.setString(0, nom);
				ps.setString(1, prenom);
				ps.setString(2, mdp);
				try(ResultSet rs = ps.executeQuery()){
					if(rs.next()) {
						return rs.getInt("ID");
					}
					rs.close();
				}
				ps.close();
			}catch(SQLException e) {
				System.out.println("Err préparation du statement dans getUserID : " + e.getMessage());
				return -1;
			}
			connexion.close();
		}catch(SQLException e) {
			System.out.println("Err connection BDD dans getUserID : " + e.getMessage());
			return -1;
		}
		return -1;
	}
	
	
	public void creerDocument(int UserID, int UserGroupNumber) {
		try(Connection connexion = connecterBDD()){
			int idMessage = -1;
			int idListMessage = -1;
			int idChat = -1;
			int idText = -1;
			
			// Création Message
			String sql = "INSERT INTO Message VALUES (NULL, NULL, ?);";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				// Insertion et ajout des valeurs
				ps.setInt(0, UserID);
				ps.executeUpdate();
				// Récupération de l'ID
				try(ResultSet rs = ps.executeQuery("SELECT LAST_INSERT_ID()")){
					if(rs.next()) {
						idMessage = rs.getInt(1);
					}
					rs.close();
				}
				ps.close();
			}catch(SQLException e) {
				System.out.println("Err préparation du statement dans creerDocument : " + e.getMessage());
			}
			
			// Création listMessage
			sql = "INSERT INTO ListMesage VALUES (NULL, ?);";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				// Insertion et ajout des valeurs
				ps.setInt(0, idMessage);
				ps.executeUpdate();
				// Récupération de l'ID
				try(ResultSet rs = ps.executeQuery("SELECT LAST_INSERT_ID()")){
					if(rs.next()) {
						idListMessage = rs.getInt(1);
					}
					rs.close();
				}
				ps.close();
			}catch(SQLException e) {
				System.out.println("Err préparation du statement dans creerDocument : " + e.getMessage());
			}
			
			// Création Chat
			sql = "INSERT INTO Chat VALUES (NULL, ?);";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				// Insertion et ajout de valeurs
				ps.setInt(0, idListMessage);
				ps.executeUpdate();
				// Récupération de l'ID
				try(ResultSet rs = ps.executeQuery("SELECT LAST_INSERT_ID()")){
					if(rs.next()) {
						idChat = rs.getInt(1);
					}
					rs.close();
				}
				ps.close();
			}catch(SQLException e) {
				System.out.println("Err préparation statement dans creerDocument : " + e.getMessage());
			}
			
			// Création du textID
			sql = "INSERT INTO Text VALUES (NULL, NULL)";
			Statement st = connexion.createStatement();
			st.executeUpdate(sql);
			try(ResultSet rs = st.executeQuery("SELECT LAST_INSERT_ID()")){
				if(rs.next()) {
					idText = rs.getInt(1);
				}
				rs.close();
			}
			st.close();
			

			// Création du document
			sql = "INSERT INTO Document VALUES "
					+ "(NULL, ?, ?, ?, ?)";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				// Insertion des valeurs
				ps.setInt(0, UserID);
				ps.setInt(1, UserGroupNumber);
				ps.setInt(2, idChat);
				ps.setInt(3, idText);
				ps.executeUpdate();
				ps.close();
			}catch(SQLException e) {
				System.out.println("Err préparation statement creerDocument : " + e.getMessage());
			}

			connexion.close();
		}catch(SQLException e) {
			System.out.println("Err connection BDD dans creerDocument : " + e.getMessage());
		}
	}

}



