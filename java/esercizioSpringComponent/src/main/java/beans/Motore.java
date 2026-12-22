package beans;

import org.springframework.stereotype.Component;

@Component
public class Motore {
	
	private int pistoni;
	
	private String tipologia;

	public Motore() {
		super();
	}

	public Motore(int pistoni, String tipologia) {
		super();
		this.pistoni = pistoni;
		this.tipologia = tipologia;
	}

	public int getPistoni() {
		return pistoni;
	}

	public void setPistoni(int pistoni) {
		this.pistoni = pistoni;
	}

	public String getTipologia() {
		return tipologia;
	}

	public void setTipologia(String tipologia) {
		this.tipologia = tipologia;
	}

	@Override
	public String toString() {
		return "Motore [pistoni=" + pistoni + ", tipologia=" + tipologia + "]";
	}

}
