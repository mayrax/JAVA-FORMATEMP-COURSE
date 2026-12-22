package net.bcsoft.arturo.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Studente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String nome;
	private String cognome;
	private String email;
	
	// crea nella tabella studente la colonna id_matricola che contiene la chiave esterna
	// tramite il collegamento @JoinColumn
	// unique true, una matricola per studente
	//nullable true, lo studente esiste senza matricola
	//cascade, le operazioni fatte su studente si ripercuotono su matricola
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name ="id_matricola", unique = true, nullable = true )
	private Matricola matricola;
	
	@OneToMany(mappedBy = "studente")
	private List<Libro> listaLibri;
	
	public Studente() {
		super();
	}
	
	
	public Studente(int id, String nome, String cognome, String email) {
		super();
		this.id = id;
		this.nome = nome;
		this.cognome = cognome;
		this.email = email;
	}
	
	
	public Studente(String nome, String cognome, String email, Matricola matricola) {
		super();
		this.nome = nome;
		this.cognome = cognome;
		this.email = email;
		this.matricola = matricola;
	}


	public Studente(String nome, String cognome, String email) {
		super();
		this.nome = nome;
		this.cognome = cognome;
		this.email = email;
	}
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCognome() {
		return cognome;
	}
	public void setCognome(String cognome) {
		this.cognome = cognome;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public Matricola getMatricola() {
		return matricola;
	}

	public void setMatricola(Matricola matricola) {
		this.matricola = matricola;
	}
	
	
	public List<Libro> getListaLibri() {
		return listaLibri;
	}


	public void setListaLibri(List<Libro> listaLibri) {
		this.listaLibri = listaLibri;
	}


	@Override
	public String toString() {
		return "Libro [id=" + id + ", nome=" + nome + ", cognome=" + cognome + ", email=" + email + "]";
	}

}
