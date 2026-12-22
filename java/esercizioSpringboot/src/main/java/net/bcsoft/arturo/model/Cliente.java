package net.bcsoft.arturo.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Cliente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int prenotazione;
	
	@Column(unique= true, nullable = false)
	private String nome;
	private String cognome;
	
	@OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
	private List<Ordine> ordineCliente;

	public Cliente() {
		super();
	}

	public Cliente(int prenotazione, String nome, String cognome) {
		super();
		this.prenotazione = prenotazione;
		this.nome = nome;
		this.cognome = cognome;
	}

	public Cliente(String nome, String cognome) {
		super();
		this.nome = nome;
		this.cognome = cognome;
	}

	public int getPrenotazione() {
		return prenotazione;
	}

	public void setPrenotazione(int prenotazione) {
		this.prenotazione = prenotazione;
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

	public List<Ordine> getOrdineCliente() {
		return ordineCliente;
	}

	public void setOrdineCliente(List<Ordine> ordineCliente) {
		this.ordineCliente = ordineCliente;
	}

	@Override
	public String toString() {
		return "Cliente [prenotazione=" + prenotazione + ", nome=" + nome + ", cognome=" + cognome + "]";
	}

}
