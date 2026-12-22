package net.bcsoft.arturo.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "film")
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String titolo;
    private String categoria;

    @OneToMany(mappedBy = "film", cascade = CascadeType.ALL)
    private List<Premio> premi = new ArrayList<>();

    public Film() {
    }

    public Film(String titolo, String categoria) {
        this.titolo = titolo;
        this.categoria = categoria;
    }


    public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public List<Premio> getPremi() {
		return premi;
	}

	public void setPremi(List<Premio> premi) {
		this.premi = premi;
	}

	@Override
    public String toString() {
        return "Film [id=" + id + ", titolo=" + titolo + ", categoria=" + categoria + "]";
    }
}
