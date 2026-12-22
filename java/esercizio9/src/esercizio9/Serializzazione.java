package esercizio9;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serializzazione {

	public static void main(String[] args) {
		
		Libro li = new Libro("il signore degli anelli","tolkien",21);
		Libro li2 = new Libro("le due torri","tolkien",18);
		
		System.out.println(li);
		
		// da mettere null se no da errore per quando si vogliono chiudere con close()
		FileOutputStream file = null;
		ObjectOutputStream out = null;
		
		try {
			// creazione del file
			file = new FileOutputStream("src/libreria.ser"); 
			// canale per potrer scrivere verso quel file
			out = new ObjectOutputStream(file);
			// scrittura nel file tramite obj
			out.writeObject(li);
			out.writeObject(li2);
			System.out.println("la scrittura nel file è avvenuta con successo");
			
		}catch(IOException e){
			e.printStackTrace();
			System.out.println("c'è stato un problema con la scrittura del file");
		}finally {
			try {
				out.close();
				file.close();
			}catch(IOException e){
				e.printStackTrace();
				System.out.println("Problemi durante la chiusura");
			}
		}

	}

}
