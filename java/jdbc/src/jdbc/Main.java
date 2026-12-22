package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

	// JDBC
	// Java Database Connettivity è un'API standard di Java, che permette di
	// collegarsi con un database relazionale, eseguire query e leggere i
	// risultati

	// Creazione del database: CREATE DATABASE studenti;

	// Creazione tabella:
	/*
	 * CREATE TABLE studente ( id INT PRIMARY KEY, nome VARCHAR(30), matricola
	 * VARCHAR(10), voto DOUBLE);
	 */

	// Aggiungere al progetto il connettore SQL, mysql-connector-j-8.2.0
	// SCaricare il file jar dal sito Maven Repository poi tsto destro sul
	// progetto, Build Path, Configure Build Path, scheda Libraries, Add 
	//External Jars, Apply, Apply and close

	public static void main(String[] args) {

		// aggiungiStudente(1, "Elia Neri", "ELNR00", 28);
		//aggiungiStudente(2, "Leone Neri", "LNNR06", 25);
		//aggiungiStudenteByPreparedStatement(3, "Paola Verdi", "PLVR10", 30);
		//aggiungiStudenteByPreparedStatement(4, "Fabio Verdi", "FBVD55", 26.5);
		//aggiornaStudenteByPreparedStatement(4, "Giovanna Neri", "GVNR88", 29);
		//aggiornaStudenteByPreparedStatement2(4, "Fabio Verdi", "FBVD88", 26.5);
		
		//eliminaStudente(4);
		
		stampaTuttiGliStudenti();
//		aggiungiStudenteByPreparedStatement(5, "Carmen Blu", "CRBL86", 21);
//		aggiungiStudenteByPreparedStatement(6, "Mario Rossi", "MRSS55", 22.5);
		System.out.println("----------------------------");
		stampaStudente(4);
		
	}

	// 1 -> Caricamento del driver
	// 2 -> Apertura della connessione
	// 3 -> Creazione Statement
	// 4 -> Esecuzione query
	// 5 -> Lettura dei risultati
	// 6 -> Chiusura delle risorse

	public static void aggiungiStudente(int id, String nome, String matricola, double voto) {

		// Componenti fondamentali di JDBC
		// Connection -> l'interfaccua che rappresenta la connessione col DB
		// Statement -> serve per eseguire le query sql

		Connection conn = null;
		Statement stmt = null;

		// jdbc -> protocollo
		// mysql -> DBMS
		// localhost -> server
		// 3306 -> porta
		// studenti -> nome del database
		String url = "jdbc:mysql://localhost:3306/studenti"; // URL di connessione
		String username = "root"; // nome utente
		String password = ""; // password

		try {
			// Caricamento del driver relativo a mysql
			Class.forName("com.mysql.cj.jdbc.Driver");

			// creazione della connessione tramite url, username, password
			conn = DriverManager.getConnection(url, username, password);

			// creazione dello statement
			stmt = conn.createStatement();

			// INSERT INTO studente (id, nome, matricola, voto) VALUES (1, "Mario", "MR025",
			// 30);
			String query = "INSERT INTO studente (id, nome, matricola, voto) VALUES (" + id + ", '" + nome + "', '"
					+ matricola + "', " + voto + ");";

			// executeUpdate -> esegue la query e ritorna un intero
			//si utilizza do solito per gli INSERT, UPDATE e DELETE
			int risultato = stmt.executeUpdate(query);

			//restituisce il numero di righe coinvolte quindi
			//se il risultato è maggiore di zero l'INSERT è stato eseguito con successo
			if (risultato > 0) {
				System.out.println(query);
			} else {
				System.out.println("Problemi con l'inserimento");
			}

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("Classe non trovata");
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		} finally {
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

	
	public static void aggiungiStudenteByPreparedStatement(int id, String nome, String matricola, double voto) {

		Connection conn = null;
		//PreparedStatement -> per query parametriche precompilate
		PreparedStatement stmt = null;

		String url = "jdbc:mysql://localhost:3306/studenti";
		String username = "root";
		String password = ""; 

		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(url, username, password);

			//istruzione SQL con punti interrogativi che verranno sostituiti dai parametri
			String query = "INSERT INTO studente (id, nome, matricola, voto) VALUES (?,?,?,?);";
			stmt = conn.prepareStatement(query);
			stmt.setInt(1, id); //il primo ? sarà sostituito da id
			stmt.setString(2, nome);
			stmt.setString(3, matricola);
			stmt.setDouble(4, voto);
			
			//execute() -> per qualcosa di generico 
			//effettua l'inserimento in base al prepareStatement scritto in precedenza
			//restituisce un boolean
			//		TRUE -> il risultato è un oggetto ResultSet, risultato di una SELECT
			//		FALSE -> il risultato è un INSERT, UPDATE o DELETE
			boolean check = stmt.execute();
			
			if(check) {
				System.out.println("Hai scritto una SELECT non un INSERT");
			}else {
				System.out.println("Inserimento avvenuto con successo");
			}
			
			

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("Classe non trovata");
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		} finally {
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
	
	
	public static void aggiornaStudenteByPreparedStatement(int id, String nome, String matricola, double voto) {

		Connection conn = null;
		PreparedStatement stmt = null;

		String url = "jdbc:mysql://localhost:3306/studenti";
		String username = "root";
		String password = ""; 

		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(url, username, password);

			
			String query = "UPDATE studente SET id = ?, nome = ?, matricola = ?, voto = ? WHERE id = ?;";
			stmt = conn.prepareStatement(query);
			stmt.setInt(1, id);
			stmt.setString(2, nome);
			stmt.setString(3, matricola);
			stmt.setDouble(4, voto);
			stmt.setInt(5, id);
			
			boolean check = stmt.execute();
			
			if(check) {
				System.out.println("Hai scritto una SELECT non un INSERT");
			}else {
				System.out.println("Aggiornamento avvenuto con successo");
			}
			
			

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("Classe non trovata");
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		} finally {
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
	
	public static void aggiornaStudenteByPreparedStatement2(int id, String nome, String matricola, double voto) {

		Connection conn = null;
		PreparedStatement stmt = null;

		String url = "jdbc:mysql://localhost:3306/studenti";
		String username = "root";
		String password = ""; 

		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(url, username, password);

			
			String query = "UPDATE studente SET nome = ?, matricola = ?, voto = ? WHERE id = ?;";
			stmt = conn.prepareStatement(query);
		
			stmt.setString(1, nome);
			stmt.setString(2, matricola);
			stmt.setDouble(3, voto);
			stmt.setInt(4, id);
			
			boolean check = stmt.execute();
			
			if(check) {
				System.out.println("Hai scritto una SELECT non un INSERT");
			}else {
				System.out.println("Aggiornamento avvenuto con successo");
			}
			
			

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("Classe non trovata");
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		} finally {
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
	
	public static void eliminaStudente(int id) {

		Connection conn = null;
		PreparedStatement stmt = null;

		String url = "jdbc:mysql://localhost:3306/studenti";
		String username = "root";
		String password = ""; 

		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(url, username, password);

			
			String query = "DELETE FROM studente WHERE id = ?;";
			stmt = conn.prepareStatement(query);

			stmt.setInt(1, id);
			
			int check = stmt.executeUpdate();
			
			if(check < 0) {
				System.out.println("Attento non hai eseguito nessuna operazione");
			}else {
				System.out.println("Eliminazione avvenuto con successo");
			}
			
			

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("Classe non trovata");
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		} finally {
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
	
	public static void stampaTuttiGliStudenti() {

		Connection conn = null;
		Statement stmt = null;
		//ResultSet -> contiene i dati restituiti da una SELECT, cioè la tabella
		//e funziona come un cursore
		ResultSet rs = null;

		String url = "jdbc:mysql://localhost:3306/studenti";
		String username = "root";
		String password = ""; 

		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(url, username, password);

			
			stmt = conn.createStatement();
			
			String query = "SELECT * FROM studente";
			
			//esecuteQuery() -> SELECT -> ritorna un oggetto RESULT SET, una tabella
			rs = stmt.executeQuery(query);
			
			//next() -> cursore che si sposta tra le righe della tabella risultanto
			//rs.getTipoDiDato(indice) -> legge il valore associato all'indice
			while(rs.next()) {
				System.out.println("Studente -> " + rs.getInt(1) + " nome: "+ rs.getString(2)
				+ " matricola: " + rs.getString(3) + " voto: " + rs.getDouble(4));
			}

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("Classe non trovata");
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		} finally {
			if(rs != null) {
				try {
					rs.close();
					rs = null;
				}catch(SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura di ResultSet");
				}
			}
			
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
	
	public static void stampaStudente(int id) {

		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		String url = "jdbc:mysql://localhost:3306/studenti";
		String username = "root";
		String password = ""; 

		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(url, username, password);

			
			String query = "SELECT * FROM studente WHERE id = ?";
			
			stmt = conn.prepareStatement(query);
			stmt.setInt(1, id);
			
			rs = stmt.executeQuery();
			
			if(rs.next()) {
				System.out.println("Studente -> " + rs.getInt(1) + " nome: "+ rs.getString(2)
				+ " matricola: " + rs.getString(3) + " voto: " + rs.getDouble(4));
			}else {
				System.out.println("Sudente con id " + id + " non trovato!");
			}

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("Classe non trovata");
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Eccezione specifica di SQL");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Eccezione generica");
		} finally {
			if(rs != null) {
				try {
					rs.close();
					rs = null;
				}catch(SQLException e) {
					e.printStackTrace();
					System.out.println("Problemi durante la chiusura di ResultSet");
				}
			}
			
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
