
package esercitazione3_B;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Date;

public class Main {

    public static void main(String[] args) {

        aggiungiStudente("AB123", "Mario", "Rossi", 20,
                "2006-05-10", "Informatica", 5);

        aggiungiStudente("CD456", "Luca", "Verdi", 22,
                "2004-03-15", "Informatica", 8);

        stampaTuttiGliStudenti();

        System.out.println("----------------------------");

        stampaStudente("AB123");

        System.out.println("----------------------------");

        aggiornaStudente("AB123", "Mario", "Bianchi", 21,
                "2006-05-10", "Informatica", 7);

        System.out.println("----------------------------");

        aggiornaStudenteByMatricola("AB123", "nome", "Mario");

        System.out.println("----------------------------");

        stampaTuttiGliStudenti();

    }

    public static void aggiungiStudente(String matricola, String nome,
            String cognome, int eta, String dataNascita,
            String nomeCorso, int esamiSostenuti) {

        Connection conn = null;
        PreparedStatement stmt = null;

        String url = "jdbc:mysql://localhost:3306/esercitazione3_B";
        String username = "root";
        String password = "";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, username, password);

            String query = "INSERT INTO studente "
                    + "(matricola, nome, cognome, eta, data_nascita, "
                    + "nome_corso, esami_sostenuti) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            stmt = conn.prepareStatement(query);

            stmt.setString(1, matricola);
            stmt.setString(2, nome);
            stmt.setString(3, cognome);
            stmt.setInt(4, eta);
            stmt.setDate(5, Date.valueOf(dataNascita));
            stmt.setString(6, nomeCorso);
            stmt.setInt(7, esamiSostenuti);

            boolean check = stmt.execute();

            if (check) {
                System.out.println("Hai scritto una SELECT non un INSERT");
            } else {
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
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                    conn = null;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void aggiornaStudente(String matricola, String nome,
            String cognome, int eta, String dataNascita,
            String nomeCorso, int esamiSostenuti) {

        Connection conn = null;
        PreparedStatement stmt = null;

        String url = "jdbc:mysql://localhost:3306/esercitazione3_B";
        String username = "root";
        String password = "";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, username, password);

            String query = "UPDATE studente SET nome = ?, cognome = ?, "
                    + "eta = ?, data_nascita = ?, nome_corso = ?, "
                    + "esami_sostenuti = ? WHERE matricola = ?";

            stmt = conn.prepareStatement(query);

            stmt.setString(1, nome);
            stmt.setString(2, cognome);
            stmt.setInt(3, eta);
            stmt.setDate(4, Date.valueOf(dataNascita));
            stmt.setString(5, nomeCorso);
            stmt.setInt(6, esamiSostenuti);
            stmt.setString(7, matricola);

            int check = stmt.executeUpdate();

            if (check > 0) {
                System.out.println("Aggiornamento avvenuto con successo");
            } else {
                System.out.println("Studente non trovato");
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
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                    conn = null;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }


	public static void aggiornaStudenteByMatricola(String matricola,
	        String attributo, String nuovoValore) {
	
	    Connection conn = null;
	    PreparedStatement stmt = null;
	
	    String url = "jdbc:mysql://localhost:3306/esercitazione3_B";
	    String username = "root";
	    String password = "";
	
	    try {
	
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        conn = DriverManager.getConnection(url, username, password);
	
	        String query = "";
	
	        switch (attributo) {
	
	            case "nome":
	                query = "UPDATE studente SET nome = ? WHERE matricola = ?";
	                break;
	
	            case "cognome":
	                query = "UPDATE studente SET cognome = ? WHERE matricola = ?";
	                break;
	
	            case "eta":
	                query = "UPDATE studente SET eta = ? WHERE matricola = ?";
	                break;
	
	            case "data_nascita":
	                query = "UPDATE studente SET data_nascita = ? WHERE matricola = ?";
	                break;
	
	            case "nome_corso":
	                query = "UPDATE studente SET nome_corso = ? WHERE matricola = ?";
	                break;
	
	            case "esami_sostenuti":
	                query = "UPDATE studente SET esami_sostenuti = ? WHERE matricola = ?";
	                break;
	
	            default:
	                System.out.println("Attributo non valido");
	                return;
	        }
	
	        stmt = conn.prepareStatement(query);
	
	        if (attributo.equals("eta") || attributo.equals("esami_sostenuti")) {
	            stmt.setInt(1, Integer.parseInt(nuovoValore));
	        } else if (attributo.equals("data_nascita")) {
	            stmt.setDate(1, Date.valueOf(nuovoValore));
	        } else {
	            stmt.setString(1, nuovoValore);
	        }
	
	        stmt.setString(2, matricola);
	
	        int check = stmt.executeUpdate();
	
	        if (check > 0) {
	            System.out.println("Aggiornamento avvenuto con successo");
	        } else {
	            System.out.println("Studente non trovato");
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


    public static void eliminaStudente(String matricola) {

        Connection conn = null;
        PreparedStatement stmt = null;

        String url = "jdbc:mysql://localhost:3306/esercitazione3_B";
        String username = "root";
        String password = "";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, username, password);

            String query = "DELETE FROM studente WHERE matricola = ?";

            stmt = conn.prepareStatement(query);
            stmt.setString(1, matricola);

            int check = stmt.executeUpdate();

            if (check > 0) {
                System.out.println("Eliminazione avvenuta con successo");
            } else {
                System.out.println("Studente non trovato");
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
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                    conn = null;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void eliminaTuttiGliStudenti() {

        Connection conn = null;
        Statement stmt = null;

        String url = "jdbc:mysql://localhost:3306/esercitazione3_B";
        String username = "root";
        String password = "";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, username, password);

            stmt = conn.createStatement();

            String query = "DELETE FROM studente";

            int check = stmt.executeUpdate(query);

            System.out.println("Studenti eliminati: " + check);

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
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                    conn = null;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void stampaTuttiGliStudenti() {

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        String url = "jdbc:mysql://localhost:3306/esercitazione3_B";
        String username = "root";
        String password = "";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, username, password);

            stmt = conn.createStatement();

            String query = "SELECT * FROM studente";

            rs = stmt.executeQuery(query);

            while (rs.next()) {

                System.out.println("Studente : "
                        + "Matricola: " + rs.getString(1)
                        + " Nome: " + rs.getString(2)
                        + " Cognome: " + rs.getString(3)
                        + " Eta: " + rs.getInt(4)
                        + " Data di nascita: " + rs.getDate(5)
                        + " Corso: " + rs.getString(6)
                        + " Esami sostenuti: " + rs.getInt(7));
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

            if (rs != null) {
                try {
                    rs.close();
                    rs = null;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (stmt != null) {
                try {
                    stmt.close();
                    stmt = null;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                    conn = null;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void stampaStudente(String matricola) {

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        String url = "jdbc:mysql://localhost:3306/esercitazione3_B";
        String username = "root";
        String password = "";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, username, password);

            String query = "SELECT * FROM studente WHERE matricola = ?";

            stmt = conn.prepareStatement(query);
            stmt.setString(1, matricola);

            rs = stmt.executeQuery();

            if (rs.next()) {

                System.out.println("Studente -> "
                        + "Matricola: " + rs.getString(1)
                        + " Nome: " + rs.getString(2)
                        + " Cognome: " + rs.getString(3)
                        + " Eta: " + rs.getInt(4)
                        + " Data di nascita: " + rs.getDate(5)
                        + " Corso: " + rs.getString(6)
                        + " Esami sostenuti: " + rs.getInt(7));

            } else {
                System.out.println("Studente con matricola "
                        + matricola + " non trovato!");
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

            if (rs != null) {
                try {
                    rs.close();
                    rs = null;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (stmt != null) {
                try {
                    stmt.close();
                    stmt = null;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                    conn = null;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
