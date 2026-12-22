package net.bcsoft.arturo.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "seggi_elettorali")

public class SeggioElettorale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(nullable = false)
    private String codice;
    
    @Column(nullable = false)
    private String citta;

    @Column(nullable = false)
    private String via;

    @Column(nullable = false)
    private String regione;
    
    @OneToMany(mappedBy = "seggio")
    private List<TesseraElettorale> tessere = new ArrayList<>();

	public SeggioElettorale() {
		super();
	}

	public SeggioElettorale(String codice, String citta, String via, String regione,
			List<TesseraElettorale> tessere) {
		super();
		this.codice = codice;
		this.citta = citta;
		this.via = via;
		this.regione = regione;
		this.tessere = tessere;
	}

	public SeggioElettorale(String codice, String citta, String via, String regione) {
		super();
		this.codice = codice;
		this.citta = citta;
		this.via = via;
		this.regione = regione;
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

	public String getCitta() {
		return citta;
	}

	public void setCitta(String citta) {
		this.citta = citta;
	}

	public String getProvincia() {
		return via;
	}

	public void setProvincia(String via) {
		this.via = via;
	}

	public String getRegione() {
		return regione;
	}

	public void setRegione(String regione) {
		this.regione = regione;
	}

	public List<TesseraElettorale> getTessere() {
		return tessere;
	}

	public void setTessere(List<TesseraElettorale> tessere) {
		this.tessere = tessere;
	}

	@Override
	public String toString() {
		return "SeggioElettorale [id=" + id + ", codice=" + codice + ", citta=" + citta + ", via=" + via
				+ ", regione=" + regione + ", tessere=" + tessere + "]";
	}
    
    
    
}