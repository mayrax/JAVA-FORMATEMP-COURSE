import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

	public static void main(String[] args) {
		// aggiungo un gatto
		//aggiungiGatto(1,"garfield",10,"arancione");
		//aggiungiGatto(2,"felix",3,"bianco");
		//aggiungiGatto(3,"sakamoto",7,"nero");
		//aggiungiGatto(4,"felix",3,"nero");
		
		// select di tutti i gatti
		//stampaGatti();
		
		// elimina un gatto
		//cancellaGatto(2);
		stampaGatti();
		
		// elimina tutti i gatti del db
		//cancellaAll();
		aggiornaByName(4,"kato");
		stampaGatti();

	}
	
	
	public static void aggiungiGatto(int microchip, String nome, int eta, String colore_pelo) {
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		
		String url = "jdbc:mysql://localhost:3306/gatti"; 
		String username = "root"; 
		String password = ""; 
		
		
		try {
			
			// Caricamento del driver relativo a mysql
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection(url,username,password);
			
			String query = "INSERT INTO gatto (microchip, nome, eta, colore_pelo) VALUES (?,?,?,?);";
			stmt = conn.prepareStatement(query);
			stmt.setInt(1,microchip); 
			stmt.setString(2, nome);
			stmt.setInt(3, eta);
			stmt.setString(4, colore_pelo);
			
			boolean check = stmt.execute();
			
			if(check) {
				System.out.println("è stata eseguito una select con successo");
			}else {
				System.out.println("operazione avvenuta con successo");
			}
			
			
			
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			System.out.println("Classe non trovata");
		}catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		}finally {
			if (stmt != null) {
				try {
					stmt.close();
					stmt = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura dello statement");
				}
			}

			if (conn != null) {
				try {
				conn.close();
					conn = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura di connection");
				}
			}
		}
	}
	
	
	
	
	public static void stampaGatti() {
		
		Connection conn = null;
		Statement stmt = null;
		
		ResultSet rs = null;
		
		
		String url = "jdbc:mysql://localhost:3306/gatti"; 
		String username = "root"; 
		String password = ""; 
		
		
		try {
			
			// Caricamento del driver relativo a mysql
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection(url,username,password);
			
			stmt = conn.createStatement();
			
			String query = "SELECT * FROM gatto";
			
			rs = stmt.executeQuery(query);
			
			while(rs.next()) {
				System.out.println("gatto -> " + rs.getInt(1) + " nome: "+ rs.getString(2)
				+ " eta: " + rs.getInt(3) + " Colore pelo: " + rs.getString(4));
			}
			
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			System.out.println("Classe non trovata");
		}catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		}finally {
			if (stmt != null) {
				try {
					stmt.close();
					stmt = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura dello statement");
				}
			}

			if (conn != null) {
				try {
					conn.close();
					conn = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura di connection");
				}
			}
		}
	}
	
	
	
	public static void cancellaGatto(int microchip) {
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		
		String url = "jdbc:mysql://localhost:3306/gatti"; 
		String username = "root"; 
		String password = ""; 
		
		
		try {
			
			// Caricamento del driver relativo a mysql
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection(url,username,password);
			
			String query = "DELETE FROM gatto WHERE microchip = ?;";
			stmt = conn.prepareStatement(query);
			stmt.setInt(1,microchip); 
			
			
			int check = stmt.executeUpdate();
			
			if(check < 0) {
				System.out.println("Attento non hai eseguito nessuna operazione");
			}else {
				System.out.println("Eliminazione avvenuto con successo");
			}
			
			
			
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			System.out.println("Classe non trovata");
		}catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		}finally {
			if (stmt != null) {
				try {
					stmt.close();
					stmt = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura dello statement");
				}
			}

			if (conn != null) {
				try {
				conn.close();
					conn = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura di connection");
				}
			}
		}
	}



	public static void cancellaAll() {
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		
		String url = "jdbc:mysql://localhost:3306/gatti"; 
		String username = "root"; 
		String password = ""; 
		
		
		try {
			
			// Caricamento del driver relativo a mysql
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection(url,username,password);
			
			String query = "DELETE FROM gatto";
			stmt = conn.prepareStatement(query);
			
			
			int check = stmt.executeUpdate();
			
			if(check < 0) {
				System.out.println("Attento non hai eseguito nessuna operazione");
			}else {
				System.out.println("Eliminazione avvenuto con successo");
			}
			
			
			
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			System.out.println("Classe non trovata");
		}catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		}finally {
			if (stmt != null) {
				try {
					stmt.close();
					stmt = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura dello statement");
				}
			}
	
			if (conn != null) {
				try {
				conn.close();
					conn = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura di connection");
				}
			}
		}
	}
	
	
	public static void aggiornaByName(int microchip, String nome) {
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		
		String url = "jdbc:mysql://localhost:3306/gatti"; 
		String username = "root"; 
		String password = ""; 
		
		
		try {
			
			// Caricamento del driver relativo a mysql
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection(url,username,password);
			
			String query = "UPDATE gatto SET nome = ? WHERE microchip = ?";
			stmt = conn.prepareStatement(query);
			stmt.setString(1,nome); 
			stmt.setInt(2, microchip);
			
			boolean check = stmt.execute();
			
			if(check) {
				System.out.println("è stata eseguito una select con successo");
			}else {
				System.out.println("operazione avvenuta con successo");
			}
			
			
			
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			System.out.println("Classe non trovata");
		}catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		}finally {
			if (stmt != null) {
				try {
					stmt.close();
					stmt = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura dello statement");
				}
			}

			if (conn != null) {
				try {
				conn.close();
					conn = null;
				} catch (SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura di connection");
				}
			}
		}
	}

}
