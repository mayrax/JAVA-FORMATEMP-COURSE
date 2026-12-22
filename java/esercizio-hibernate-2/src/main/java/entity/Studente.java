package entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "studente")
public class Studente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String nome;
	private String cognome;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "matricola_id")
	private Matricola matricola;
	
	
	@ManyToMany
	@JoinTable(name = "corso_studente", joinColumns = @JoinColumn(name = "studente_id"),
										inverseJoinColumns = @JoinColumn(name = "corso_id"))
	private List <Corso> corsi = new ArrayList<>();
	

	public Studente() {
		super();
	}
	
	public Studente(String nome, String cognome) {
		super();
		this.nome = nome;
		this.cognome = cognome;
	}
	
	
	public void aggiungiCorso(Corso corso) {
		this.corsi.add(corso);
		corso.getStudenti().add(this);
	}
	

	public int getId() {
		return id;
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
	

	public Matricola getMatricola() {
		return matricola;
	}

	public void setMatricola(Matricola matricola) {
		this.matricola = matricola;
	}
	

	public List<Corso> getCorsi() {
		return corsi;
	}

	public void setCorsi(List<Corso> corsi) {
		this.corsi = corsi;
	}

	@Override
	public String toString() {
		return "Studente [id=" + id + ", nome=" + nome + ", cognome=" + cognome + "]";
	}
	
	
}

