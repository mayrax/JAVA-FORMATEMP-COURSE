package net.bcsoft.arturo.model;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "tessere_elettorali")

public class TesseraElettorale {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
 
    @Column(nullable = false, unique = true)
    private String numeroTessera;
 

    @Column(nullable = false)
    private LocalDate scadenza;
 

    @OneToOne()
    @JoinColumn(name = "persona_id", nullable = false, unique = true)
    private Persona persona;
 

    @ManyToOne()
    @JoinColumn(name = "seggio_id", nullable = false)
    private SeggioElettorale seggio;


	public TesseraElettorale() {
		super();
	}


	public TesseraElettorale(String numeroTessera, LocalDate scadenza, Persona persona, SeggioElettorale seggio) {
		super();
		this.numeroTessera = numeroTessera;
		this.scadenza = scadenza;
		this.persona = persona;
		this.seggio = seggio;
	}


	public TesseraElettorale(String numeroTessera, LocalDate scadenza, Persona persona) {
		super();
		this.numeroTessera = numeroTessera;
		this.scadenza = scadenza;
		this.persona = persona;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getNumeroTessera() {
		return numeroTessera;
	}


	public void setNumeroTessera(String numeroTessera) {
		this.numeroTessera = numeroTessera;
	}


	public LocalDate getScadenza() {
		return scadenza;
	}


	public void setScadenza(LocalDate scadenza) {
		this.scadenza = scadenza;
	}


	public Persona getPersona() {
		return persona;
	}


	public void setPersona(Persona persona) {
		this.persona = persona;
	}


	public SeggioElettorale getSeggio() {
		return seggio;
	}


	public void setSeggio(SeggioElettorale seggio) {
		this.seggio = seggio;
	}


	@Override
	public String toString() {
		return "TesseraElettorale [id=" + id + ", numeroTessera=" + numeroTessera + ", scadenza=" + scadenza
				+ ", persona=" + persona + ", seggio=" + seggio + "]";
	}
    
    
    
}
 