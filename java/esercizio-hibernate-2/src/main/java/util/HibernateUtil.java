package util;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.service.ServiceRegistry;

import entity.Studente;
import entity.Matricola;
import entity.Corso;


//Classe di configurazione di Hibernate
public class HibernateUtil {

	private static SessionFactory sessionFactory;

	public static SessionFactory getSessionFactory() {
		if (sessionFactory == null) {

			// Configurare la connessione col database
			Configuration config = new Configuration();
			Properties settings = new Properties();

			// Carica il driver
			settings.put(Environment.DRIVER, "com.mysql.cj.jdbc.Driver");

			// URL per aprire la connessione
			settings.put(Environment.URL, "jdbc:mysql://localhost:3306/esercizio_hibernate_2");

			// Credenziali di accesso
			settings.put(Environment.USER, "root");
			settings.put(Environment.PASS, "");

			// Dialect
			settings.put(Environment.DIALECT, "org.hibernate.dialect.MySQL8Dialect");

			// Mostra le query in console
			settings.put(Environment.SHOW_SQL, "true");

			// Una sessione per ogni thread
			settings.put(Environment.CURRENT_SESSION_CONTEXT_CLASS, "thread");

			// Controlla il database e aggiorna
			settings.put(Environment.HBM2DDL_AUTO, "update");

			// Settare le proprietà nell'oggetto config
			config.setProperties(settings);

			// Mapping delle classi
			config.addAnnotatedClass(Studente.class);
			config.addAnnotatedClass(Matricola.class);
			config.addAnnotatedClass(Corso.class);

			// Creazione del registro dei servizi, che rappresenta l'insime dei componenti
			// di cui Hibernate ha bisogno per funzionare
			ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().applySettings(config.getProperties())
					.build();

			// Creazione della SessionFactory passandogli il registro dei servizi
			sessionFactory = config.buildSessionFactory(serviceRegistry);

		}
		return sessionFactory;
	}

}
