package com.esempio.hibernate.entity;

import jakarta.persistence.*;

@Entity                      // questa classe è una tabella
@Table(name = "persona")     // nome della tabella
public class Persona {

    @Id                                                   // chiave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // auto increment
    private int id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "cognome")
    private String cognome;

    @Column(name = "indirizzo")
    private String indirizzo;

    @Column(name = "professione")
    private String professione;

    @Column(name = "eta")
    private int eta;

    // Hibernate richiede un costruttore vuoto
    public Persona() {}

    // costruttore senza id (lo genera il DB)
    public Persona(String nome, String cognome, String indirizzo, String professione, int eta) {
        this.nome = nome;
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.professione = professione;
        this.eta = eta;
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

	public String getIndirizzo() {
		return indirizzo;
	}

	public void setIndirizzo(String indirizzo) {
		this.indirizzo = indirizzo;
	}

	public String getProfessione() {
		return professione;
	}

	public void setProfessione(String professione) {
		this.professione = professione;
	}

	public int getEta() {
		return eta;
	}

	public void setEta(int eta) {
		this.eta = eta;
	}

	@Override
    public String toString() {
        return "Persona [id=" + id + ", nome=" + nome + ", cognome=" + cognome
                + ", indirizzo=" + indirizzo + ", professione=" + professione + ", eta=" + eta + "]";
    }
}