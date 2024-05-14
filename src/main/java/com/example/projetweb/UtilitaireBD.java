package com.example.projetweb;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;

import jakarta.servlet.ServletContext;

public class UtilitaireBD {
	protected static String bdUrl;
	protected static String bdLogin;
	protected static String bdPassword;
	
	protected static String errMessage;
	
	protected static ArrayList<Groupe> listeGroupes;
	protected static ArrayList<Document> listeDocuments;
	
	public static void init(ServletContext context) {
		try {
			Class.forName(context.getInitParameter("JDBC_DRIVER"));
			bdUrl = context.getInitParameter("JDBC_URL");
			bdLogin = context.getInitParameter("JDBC_LOGIN");
			bdPassword = context.getInitParameter("JDBC_PASSWORD");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	public static Connection connecterBDD() throws SQLException {
		Connection connexion = DriverManager.getConnection(bdUrl, bdLogin, bdPassword);
		return connexion;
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
			String sql = "SELECT * FROM Users "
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
	
	public static boolean documentExists(String nom) throws FileNotFoundException, IOException {
		boolean docTrouve = false;
		try {
			Connection c = connecterBDD();
			String sql = "SELECT * FROM Documents "
					+ "WHERE Nom = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setString(1, nom);
			
			ResultSet rs = pst.executeQuery();
			
			docTrouve = rs.next();
			
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return docTrouve;
	}
	
	public static Utilisateur ajouterUtilisateur(String nom, String prenom, String email, String mdp, int groupeId) throws FileNotFoundException, IOException {		
		int rowsAffected = 0;
		if(userExists(nom, prenom, email, mdp)){
			errMessage = "Informations déjà existantes !";
			return null;
		}
		else {
			try {
				Connection c = connecterBDD();
				String sql = "INSERT INTO Users (Nom, Prenom, email, Mdp, GroupeID) "
							 +"VALUES(?, ?, ?, ?, ?);";
				
				PreparedStatement pst = c.prepareStatement(sql);
				pst.setString(1, nom); 
				pst.setString(2, prenom);
				pst.setString(3, email);
				pst.setString(4, mdp);
				pst.setInt(5, groupeId);
				
				rowsAffected = pst.executeUpdate();
	
				pst.close();
				c.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}	
		}
		if(rowsAffected > 0) {
			System.out.println("Succès de l'inscription de l'utilisateur.");
			return new Utilisateur(nom, prenom, email, mdp, groupeId);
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
	
	public static int getUserGroupeId(String email, String mdp) throws IOException, FileNotFoundException{
		int idg = -1;
		try {
			Connection c = connecterBDD();
			String sql = "SELECT ID, GroupeID FROM Users "
					+ "WHERE Email = ? AND Mdp = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setString(1, email);
			pst.setString(2, mdp);
			
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				idg = rs.getInt("GroupeID");
			}	
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		if(idg == -1) {
			System.out.println("Aucun groupe correspondant à cet utilisateur.");
		}
		else {
			System.out.println("GroupeID trouvé : "+idg);
		}
		return idg;
	}
	
	public static Document ajouterDocument(String nom, int groupeId) throws IOException, FileNotFoundException {		
		int rowsAffected = 0;
		if(documentExists(nom)){
			errMessage = "Un document du même nom existe déjà !";
			return null;
		}
		else {
			try {
				Connection c = connecterBDD();
				String sql = "INSERT INTO Documents (GroupeID, Nom) "
							 +"VALUES(?, ?);";
				
				PreparedStatement pst = c.prepareStatement(sql);
				pst.setInt(1, groupeId); 
				pst.setString(2, nom);
				
				rowsAffected = pst.executeUpdate();
	
				pst.close();
				c.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}	
		}
		if(rowsAffected > 0) {
			System.out.println("Succès de l'ajout du document.");
			return new Document(nom, groupeId);
		}
		else {
			System.out.println("Echèc de l'ajout du document");
			errMessage = "Les informations saisies sont incorrectes !";
			return null;
		}
	}
	
	public static void modifierDocument(int id, String texte) throws IOException, FileNotFoundException {		
		int rowsAffected = 0;
		try {
			Connection c = connecterBDD();
			String sql = "UPDATE Documents SET Texte = ? "
						 +"WHERE ID = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setString(1, texte); 
			pst.setInt(2, id);
			
			rowsAffected = pst.executeUpdate();

			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		if(rowsAffected > 0) {
			System.out.println("Document modifier avec succès.");
		}
		else {
			System.out.println("Echèc de modification du document");
		}
	}
	
	
	public static String getTextDocument(int id) throws IOException, FileNotFoundException{
		String texte = "";
		try {
			Connection c = connecterBDD();
			String sql = "SELECT ID, Texte "
					+ "FROM Documents "
					+ "WHERE ID = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setInt(1, id);
			
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				texte = rs.getString("Texte");
			}	
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		if(texte != "" && texte != null) {
			System.out.println("Texte trouvé avec succès.");
		}
		else {
			System.out.println("Texte non trouvé.");
		}
		return texte;
	}
	
	public static int ajouterGroupe(String nom) {		
		int rowsAffected = 0;
		int groupeId = -1;
		
		try {
			if(groupeExists(nom)){
				return groupeId;
			}
			else {
				Connection c = connecterBDD();
			    String sql = "INSERT INTO Groupes (Nom) VALUES (?)";

			    PreparedStatement pst = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			    pst.setString(1, nom); 

			    rowsAffected = pst.executeUpdate();
			    if (rowsAffected > 0) {
			        // Récupérer l'ID généré automatiquement
			        ResultSet rs = pst.getGeneratedKeys();
			        if (rs.next()) {
			            groupeId = rs.getInt(1); // Récupérer l'ID du groupe
			        }
			    }

			    pst.close();
			    c.close();	
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return groupeId;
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
	
	public static void chargerDocuments() throws IOException {	
		listeDocuments = new ArrayList<>();
		try {
			Connection c = connecterBDD();
			String sql = "SELECT ID, GroupeID, Nom, Texte, DateCreation "
					+ "FROM Documents;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			ResultSet rs = pst.executeQuery();
			
			int id, gId;
			String nom, texte;
			Date d;
			
			while(rs.next()) {
				 id = rs.getInt("ID");
				 gId = rs.getInt("GroupeID"); 
				 nom = rs.getString("Nom");
				 texte = rs.getString("Texte") != null ? rs.getString("Texte") : "";
				 Timestamp timestamp = rs.getTimestamp("DateCreation");
				 Instant instant = timestamp.toInstant();
				 d = Date.from(instant);

				 listeDocuments.add(new Document(id, nom, texte, gId, d));
			}
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		// afficher un message du résultat
		String res = !listeDocuments.isEmpty() ? "Liste de documents chargée avec succés : "+listeDocuments.size() : "La liste de documents est vide!";
		System.out.println(res);
	}
	
	public static void supprimerDocument(int id) {
		int i = -1;
		try {
			Connection c = connecterBDD();
		
			String sql = "DELETE FROM Documents "
					+ "WHERE id = ? ;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setInt(1, id);
			
			i = pst.executeUpdate();
			
			// supprimer la tache de listeTaches
			if(i == 0) {
				// récupérer la tâche
				Document doc = null;
				for(Document d : listeDocuments) {
					if(d.getId() == id) {
						doc = d;
						i = id;
					}
				}
				// effectuer la suppression
				if(doc != null) {
					listeDocuments.remove(doc);
					//listeDocuments.removeIf(d -> d.getId() == id);
				}
			}
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		if(i != -1) {
			System.out.println("Document supprimé avec succès");
		}
		else {
			System.out.println("Echèc de surpression du document");
		}
	}
}



