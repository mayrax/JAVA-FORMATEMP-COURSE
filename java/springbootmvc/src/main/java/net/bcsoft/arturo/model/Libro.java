package net.bcsoft.arturo.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Libro {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String titolo;
	private String autore;
	private String descrizione;
	
	@Column(unique = true) // il campo non può avere valori duplicati
	private String isbn;
	
	//@ManyToOne
	//@JoinColumn(name = "id_studente")
	//private Studente studente;
	
	// Alternativa al codice sopra
	
	@Column(name = "id_studente")
	@Nullable // permette il valore null
	private int idStudente; // chiave esterna valore int sul db
	
	// instartable false e updatable false servono per indicare di
	//non utilizzare il campo studente per fare le operazioni di 
	// inserimento e aggiornamento, opzioni necessarie per evitare
	//conflitti, perchè abbiamo due attributi che lavorano sulla stessa
	// colonna id_studente
	@ManyToOne
	@JoinColumn(name = "id_studente", insertable = false, updatable = false, nullable = true)
	private Studente studente; // serve solo per leggere l'oggetto
	
	

	public Libro() {
		super();
	}

	public Libro(int id, String titolo, String autore, String descrizione, String isbn) {
		super();
		this.id = id;
		this.titolo = titolo;
		this.autore = autore;
		this.descrizione = descrizione;
		this.isbn = isbn;
	}

	public Libro(String titolo, String autore, String descrizione, String isbn) {
		super();
		this.titolo = titolo;
		this.autore = autore;
		this.descrizione = descrizione;
		this.isbn = isbn;
	}
	
	

	public Libro(String titolo, String autore, String descrizione, String isbn, int idStudente) {
		super();
		this.titolo = titolo;
		this.autore = autore;
		this.descrizione = descrizione;
		this.isbn = isbn;
		this.idStudente = idStudente;
	}

	public Libro(String titolo, String autore, String descrizione, String isbn, int idStudente, Studente studente) {
		super();
		this.titolo = titolo;
		this.autore = autore;
		this.descrizione = descrizione;
		this.isbn = isbn;
		this.idStudente = idStudente;
		this.studente = studente;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public String getAutore() {
		return autore;
	}

	public void setAutore(String autore) {
		this.autore = autore;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	@Override
	public String toString() {
		return "Libro [id=" + id + ", titolo=" + titolo + ", autore=" + autore + ", descrizione=" + descrizione
				+ ", isbn=" + isbn + "]";
	}
	
}
