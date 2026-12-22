package entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "richiesta_ferie")
public class RichiestaFerie {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "data_creazione")
	private Date dataCreazione;
	@Column(name = "data_modifica")
	private Date dataModifica;
	@Column(name = "email_aziendale")
	private String emailAziendale;
	@Column(name = "giorno_inizio")
	private Date giornoInizio;
	@Column(name = "giorno_fine")
	private Date giornoFine;
	private String motivazione;
	private String stato;
	@Column(name = "motivazione_rifiuto")
	private String motivazioneRifiuto;
	
	
	public RichiestaFerie() {
		super();
	}
	
	
	public RichiestaFerie(Date dataCreazione, Date dataModifica, String emailAziendale, Date giornoInizio,
			Date giornoFine, String motivazione, String stato, String motivazioneRifiuto) {
		super();
		this.dataCreazione = dataCreazione;
		this.dataModifica = dataModifica;
		this.emailAziendale = emailAziendale;
		this.giornoInizio = giornoInizio;
		this.giornoFine = giornoFine;
		this.motivazione = motivazione;
		this.stato = stato;
		this.motivazioneRifiuto = motivazioneRifiuto;
	}


	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Date getDataCreazione() {
		return dataCreazione;
	}
	public void setDataCreazione(Date dataCreazione) {
		this.dataCreazione = dataCreazione;
	}
	public Date getDataModifica() {
		return dataModifica;
	}
	public void setDataModifica(Date dataModifica) {
		this.dataModifica = dataModifica;
	}
	public String getEmailAziendale() {
		return emailAziendale;
	}
	public void setEmailAziendale(String emailAziendale) {
		this.emailAziendale = emailAziendale;
	}
	public Date getGiornoInizio() {
		return giornoInizio;
	}
	public void setGiornoInizio(Date giornoInizio) {
		this.giornoInizio = giornoInizio;
	}
	public Date getGiornoFine() {
		return giornoFine;
	}
	public void setGiornoFine(Date giornoFine) {
		this.giornoFine = giornoFine;
	}
	public String getMotivazione() {
		return motivazione;
	}
	public void setMotivazione(String motivazione) {
		this.motivazione = motivazione;
	}
	public String getStato() {
		return stato;
	}
	public void setStato(String stato) {
		this.stato = stato;
	}
	public String getMotivazioneRifiuto() {
		return motivazioneRifiuto;
	}
	public void setMotivazioneRifiuto(String motivazioneRifiuto) {
		this.motivazioneRifiuto = motivazioneRifiuto;
	}

	@Override
	public String toString() {
		return "RichiestaFerie [id=" + id + ", dataCreazione=" + dataCreazione + ", dataModifica=" + dataModifica
				+ ", emailAziendale=" + emailAziendale + ", giornoInizio=" + giornoInizio + ", giornoFine=" + giornoFine
				+ ", motivazione=" + motivazione + ", stato=" + stato + ", motivazioneRifiuto=" + motivazioneRifiuto
				+ "]";
	}
	

}
