package com.esempio.hibernate.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "automobile")
public class Automobile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "marca")
    private String marca;

    @Column(name = "modello")
    private String modello;

    @Column(name = "targa")
    private String targa;

    @Column(name = "numero_telaio")
    private String numeroTelaio;

    @Column(name = "tipo_trazione")
    private String tipoTrazione;

    public Automobile() {}

    public Automobile(String marca, String modello, String targa, String numeroTelaio, String tipoTrazione) {
        this.marca = marca;
        this.modello = modello;
        this.targa = targa;
        this.numeroTelaio = numeroTelaio;
        this.tipoTrazione = tipoTrazione;
    }

	public int getId() {
		return id;
	}


	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModello() {
		return modello;
	}

	public void setModello(String modello) {
		this.modello = modello;
	}

	public String getTarga() {
		return targa;
	}

	public void setTarga(String targa) {
		this.targa = targa;
	}

	public String getNumeroTelaio() {
		return numeroTelaio;
	}

	public void setNumeroTelaio(String numeroTelaio) {
		this.numeroTelaio = numeroTelaio;
	}

	public String getTipoTrazione() {
		return tipoTrazione;
	}

	public void setTipoTrazione(String tipoTrazione) {
		this.tipoTrazione = tipoTrazione;
	}

	@Override
	public String toString() {
		return "Automobile [id=" + id + ", marca=" + marca + ", modello=" + modello + ", targa=" + targa
				+ ", numeroTelaio=" + numeroTelaio + ", tipoTrazione=" + tipoTrazione + "]";
	}
	
	

    
}