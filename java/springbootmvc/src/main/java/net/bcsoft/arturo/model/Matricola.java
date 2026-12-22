package net.bcsoft.arturo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Matricola {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(unique= true, nullable = false)
	private String codice;
	
	//ogni studente ha una sola matricola
	//ogni matricola ha solo uno studente
	@OneToOne(mappedBy = "matricola")
	private Studente studente;
	

	public Matricola() {
		super();
	}

	public Matricola(int id, String codice) {
		super();
		this.id = id;
		this.codice = codice;
	}

	public Matricola(String codice) {
		super();
		this.codice = codice;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCodice() {
		return codice;
	}

	public void setCodice(String codice) {
		this.codice = codice;
	}
	

	public Studente getStudente() {
		return studente;
	}

	public void setStudente(Studente studente) {
		this.studente = studente;
	}

	@Override
	public String toString() {
		return "Matricola [id=" + id + ", codice=" + codice + "]";
	}

}
