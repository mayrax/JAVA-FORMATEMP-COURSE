package test;

import java.util.Date;
import java.util.List;

import dao.RichiestaFerieDao;
import entity.RichiestaFerie;

public class Main {
	   public static void main(String[] args) {

	        RichiestaFerieDao dao = new RichiestaFerieDao();

	        // 1. CREAZIONE DI UNA RICHIESTA FERIE
	        RichiestaFerie richiesta = new RichiestaFerie();

	        richiesta.setDataCreazione(new Date());
	        richiesta.setDataModifica(new Date());
	        richiesta.setEmailAziendale("marco.rossi@gmail.com");
	        richiesta.setGiornoInizio(new Date(126, 5, 10));
	        richiesta.setGiornoFine(new Date(126, 5, 20));
	        richiesta.setMotivazione("Vacanza invernale");
	        richiesta.setStato("Approvata");
	        richiesta.setMotivazioneRifiuto(null);

	        
	        
	        // 2. SALVATAGGIO
	        dao.save(richiesta);

	        System.out.println("\n--- RICHIESTA SALVATA ---");
	        System.out.println(richiesta);

	        // 3. RICERCA PER ID
	        int id = richiesta.getId();

	        RichiestaFerie trovata = dao.findById(id);

	        System.out.println("\n--- RICERCA PER ID ---");
	        System.out.println(trovata);

	        // 4. VISUALIZZAZIONE DI TUTTE LE RICHIESTE
	        List<RichiestaFerie> lista = dao.findAll();

	        System.out.println("\n--- TUTTE LE RICHIESTE FERIE ---");

	        for (RichiestaFerie rf : lista) {
	            System.out.println(rf);
	        }

	        // 5. MODIFICA DI UNA RICHIESTA
	        if (trovata != null) {

	            trovata.setStato("Approvata");
	            trovata.setDataModifica(new Date());

	            dao.update(trovata);

	            System.out.println("\n--- RICHIESTA MODIFICATA ---");
	            System.out.println(dao.findById(id));
	        }
	        

	        // 6. ELIMINAZIONE

	       
	        //dao.delete(3);

	        //System.out.println("\n--- RICHIESTA ELIMINATA ---");
	        //System.out.println(dao.findById(3));
	        

	    }

}
