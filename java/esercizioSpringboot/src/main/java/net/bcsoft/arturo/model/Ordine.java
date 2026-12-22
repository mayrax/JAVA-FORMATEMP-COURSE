package net.bcsoft.arturo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Ordine {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String tipo;
	private String nome;

	@ManyToOne
	@JoinColumn(name = "prenotazione_cliente")
	private Cliente cliente;

	public Ordine() {
		super();
	}

	public Ordine(int id, String tipo, String nome, Cliente cliente) {
		super();
		this.id = id;
		this.tipo = tipo;
		this.nome = nome;
		this.cliente = cliente;
	}

	public Ordine(String tipo, String nome, Cliente cliente) {
		super();
		this.tipo = tipo;
		this.nome = nome;
		this.cliente = cliente;
	}
	
	

	public Ordine(String tipo, String nome) {
		super();
		this.tipo = tipo;
		this.nome = nome;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	@Override
	public String toString() {
		return "Ordine [id=" + id + ", tipo=" + tipo + ", nome=" + nome + ", cliente=" + cliente + "]";
	}

}