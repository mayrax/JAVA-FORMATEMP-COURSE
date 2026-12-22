package entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "corso")
public class Corso {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String descrizione;
	
	private String Denominazione;
	
	@ManyToMany(mappedBy = "corsi")
	private List <Studente> studenti = new ArrayList<>();	
	
	
	public Corso() {
		super();
	}


	public Corso(String descrizione, String denominazione) {
		super();
		this.descrizione = descrizione;
		Denominazione = denominazione;
	}


	public int getId() {
		return id;
	}


	public String getDescrizione() {
		return descrizione;
	}


	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}


	public String getDenominazione() {
		return Denominazione;
	}


	public void setDenominazione(String denominazione) {
		Denominazione = denominazione;
	}


	public List<Studente> getStudenti() {
		return studenti;
	}


	public void setStudenti(List<Studente> studenti) {
		this.studenti = studenti;
	}


	@Override
	public String toString() {
		return "Corso [id=" + id + ", descrizione=" + descrizione + ", Denominazione=" + Denominazione + "]";
	}
	

}
