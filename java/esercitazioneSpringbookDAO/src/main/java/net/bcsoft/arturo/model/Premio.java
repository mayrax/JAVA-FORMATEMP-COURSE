package net.bcsoft.arturo.model;

import jakarta.persistence.*;

@Entity 
@Table(name = "premi")
public class Premio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nome;
    private String categoria;

    @ManyToOne()
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    public Premio() {
    }

    public Premio(String nome, String categoria, Film film) {
        this.nome = nome;
        this.categoria = categoria;
        this.film = film;
    }


    public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public Film getFilm() {
		return film;
	}

	public void setFilm(Film film) {
		this.film = film;
	}

	@Override
    public String toString() {
        return "Premio [id=" + id + ", nome=" + nome + ", categoria=" + categoria + ", film=" + film + "]";
    }
}
