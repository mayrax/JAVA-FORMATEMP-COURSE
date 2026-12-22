package entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "gioco_da_tavolo")
public class GiocoDaTavolo {
	
    @Id
    @Column(name = "nome")
    private String nome;                    

    @Column(name = "casa_produttrice")
    private String casaProduttrice;

    @Column(name = "numero_min_giocatori")
    private int numeroMinGiocatori;

    @Column(name = "numero_max_giocatori")
    private int numeroMaxGiocatori;

    @Column(name = "eta_minima")
    private int etaMinima;
    
    
    @OneToMany(mappedBy = "gioco",cascade = CascadeType.ALL)
    private List <Partecipante> partecipanti = new ArrayList<>();
    
    
	public GiocoDaTavolo() {
		super();
	}


	public GiocoDaTavolo(String nome, String casaProduttrice, int numeroMinGiocatori, int numeroMaxGiocatori,
			int etaMinima) {
		super();
		this.nome = nome;
		this.casaProduttrice = casaProduttrice;
		this.numeroMinGiocatori = numeroMinGiocatori;
		this.numeroMaxGiocatori = numeroMaxGiocatori;
		this.etaMinima = etaMinima;
	}
	
	public void addPartecipante(Partecipante p){
		this.partecipanti.add(p);
		p.setGioco(this);
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getCasaProduttrice() {
		return casaProduttrice;
	}


	public void setCasaProduttrice(String casaProduttrice) {
		this.casaProduttrice = casaProduttrice;
	}


	public int getNumeroMinGiocatori() {
		return numeroMinGiocatori;
	}


	public void setNumeroMinGiocatori(int numeroMinGiocatori) {
		this.numeroMinGiocatori = numeroMinGiocatori;
	}


	public int getNumeroMaxGiocatori() {
		return numeroMaxGiocatori;
	}


	public void setNumeroMaxGiocatori(int numeroMaxGiocatori) {
		this.numeroMaxGiocatori = numeroMaxGiocatori;
	}


	public int getEtaMinima() {
		return etaMinima;
	}


	public void setEtaMinima(int etaMinima) {
		this.etaMinima = etaMinima;
	}


	public List<Partecipante> getPartecipanti() {
		return partecipanti;
	}


	public void setPartecipanti(List<Partecipante> partecipanti) {
		this.partecipanti = partecipanti;
	}


	@Override
	public String toString() {
		return "GiocoDaTavolo [nome=" + nome + ", casaProduttrice=" + casaProduttrice + ", numeroMinGiocatori="
				+ numeroMinGiocatori + ", numeroMaxGiocatori=" + numeroMaxGiocatori + ", etaMinima=" + etaMinima
				+ "]";
	}
    

}
