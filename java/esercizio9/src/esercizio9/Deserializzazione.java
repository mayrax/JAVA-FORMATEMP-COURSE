package esercizio9;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;


public class Deserializzazione {

	public static void main(String[] args) {
		FileInputStream file = null;
		ObjectInputStream in = null;
		
		
		try {
			file = new FileInputStream("src/libreria.ser");
			in = new ObjectInputStream(file);
			
			Object obj = in.readObject();
			Object obj2 = in.readObject();
			
			if (obj instanceof Libro) {
				Libro li = (Libro) obj;
				Libro li2 = (Libro) obj2;
				System.out.println(li);
				System.out.println(li2);
				System.out.println("file letto con successo");
			}
		}catch (IOException e){
			e.printStackTrace();
			System.out.println("problema con la deserializzazione");
			
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("problema con la classe Object nella lettura di in");
			
		}finally {
			try {
				in.close();
				file.close();
				
			}catch(IOException e){
				e.printStackTrace();
				System.out.println("c'è stato un problema di chiusura dell'oggetto");
			}
		}
		

	}

}
