package beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Automobile {
	
	private String targa;
	
	private String brand;
	
	private Motore motore;

	public String getTarga() {
		return targa;
	}

	public void setTarga(String targa) {
		this.targa = targa;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public Motore getMotore() {
		return motore;
	}
	
	@Autowired
	public void setMotore(Motore motore) {
		this.motore = motore;
	}

	public Automobile() {
		super();
	}


	public Automobile(String targa, String brand, Motore motore) {
		super();
		this.targa = targa;
		this.brand = brand;
		this.motore = motore;
	}

	@Override
	public String toString() {
		return "Automobile [targa=" + targa + ", brand=" + brand + ", motore=" + motore + "]";
	}
	

}
