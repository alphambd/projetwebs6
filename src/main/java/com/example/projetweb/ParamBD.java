package com.example.projetweb;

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
	
	public Connection connecterBDD() throws SQLException {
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
	
	public void creerNouveauUser(String nom, String prenom, String pseudo, String mdp, String role) {
		try (Connection connexion = connecterBDD()){
			String sql = "INSERT INTO User"
					+ "VALUES (NULL, ?, ?, ?, ?, ?)"
					+ ";";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
			ps.setString(0, nom);
			ps.setString(1, prenom);
			ps.setString(2, pseudo);
			ps.setString(3, mdp);
			ps.setString(4, role);
	
			ps.executeUpdate();
			ps.close();
			}catch(SQLException e) {
				System.out.println("Erreur lors de la préparation de la déclaration de CreerNouveauUser : " + e.getMessage());
			}
			connexion.close();
		}catch(SQLException e) {
			System.out.println("Erreur lors de la connexion à la BDD : " + e.getMessage());
		}
		
		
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
			int idChat = -1;
			int idText = -1;
			
			// Création Message
			String sql = "INSERT INTO Chat VALUES (NULL, NULL, ?, ?);";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				// Insertion et ajout des valeurs
				ps.setInt(0, UserID);
				ps.setInt(1, UserGroupNumber);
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
				System.out.println("Err préparation du statement dans creerDocument : " + e.getMessage());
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
	
	
	public void posterMessage(String message, int DocumentID) {

		try(Connection connexion = connecterBDD()){
			int idOwner = -1;
			int idGroup = -1;
			String sql = "SELECT UsersID, OwnerID FROM Document "
					+ "WHERE ID = ?;";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				ps.setInt(0, DocumentID);
				ResultSet rs = ps.executeQuery();
				if(rs.next()) {
					idGroup = rs.getInt("UsersID");
					idOwner = rs.getInt("OwnerID");
				}
				ps.close();
			}catch(SQLException e) {
				System.out.println("Err préparation du statement pour message dans le chat : " + e.getMessage());			
			}
			
			sql = "INSERT INTO Chat VALUES "
					+ "(NULL, ?, ?, ?)";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				ps.setString(0, message);
				ps.setInt(1, idOwner);
				ps.setInt(2, idGroup);
				ps.executeUpdate();
				ps.close();
			}catch(SQLException e) {
				System.out.println("Err préparation de statement pour stockage de message : " + e.getMessage());
			}
			
		connexion.close();
		}catch(SQLException e) {
			System.out.println("Err connexion BDD : " + e.getMessage());
		}
		
	}
	
	
	public void recupererMessages(int documentID) {
		
		try(Connection connexion = connecterBDD()){
			int idOwner = -1;
			int idGroup = -1;
			String sql = "SELECT UsersID, OwnerID FROM Document "
					+ "WHERE ID = ?;";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				ps.setInt(0, documentID);
				ResultSet rs = ps.executeQuery();
				if(rs.next()) {
					idGroup = rs.getInt("UsersID");
					idOwner = rs.getInt("OwnerID");
				}
				ps.close();
			}catch(SQLException e) {
				System.out.println("Err préparation du statement pour message dans le chat : " + e.getMessage());			
			}
		
			ArrayList<String> messages = new ArrayList<>();
			sql = "SELECT Content FROM Chat "
					+ "WHERE OwnerID = ? AND GroupID = ?;";
			try(PreparedStatement ps = connexion.prepareStatement(sql)){
				ps.setInt(0, idOwner);
				ps.setInt(1, idGroup);
				ResultSet rs = ps.executeQuery();
				while(rs.next()) {
					String contenuMessage = rs.getString("Content");
					System.out.println("Message récupéré : " + contenuMessage);
					messages.add(contenuMessage);
				}
				ps.close();
			}catch(SQLException e) {
				System.out.println("Err préparation du statement pour récup les messages dans le chat : " + e.getMessage());			
			}
		connexion.close();
		}catch(SQLException e) {
			System.out.println("Err connexion BDD dans recuperer message" + e.getMessage());
		}
	}

}



