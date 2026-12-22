package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "matricola")
public class Matricola {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	
	private String matricola;
	
	
	@OneToOne(mappedBy = "matricola")
	private Studente studente;


	public Matricola() {
		super();
	}


	public Matricola(String matricola) {
		super();
		this.matricola = matricola;
	}


	public int getId() {
		return id;
	}


	public String getMatricola() {
		return matricola;
	}


	public void setMatricola(String matricola) {
		this.matricola = matricola;
	}


	public Studente getStudente() {
		return studente;
	}


	public void setStudente(Studente studente) {
		this.studente = studente;
	}


	@Override
	public String toString() {
		return "Matricola [id=" + id + ", matricola=" + matricola + "]";
	}
	

}
