package net.bcsoft.arturo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import net.bcsoft.arturo.model.Studente;

//JpaRepository interfaccia che permette di gestire il database
// tramite gli oggetti java senza scrivere noi il codice
// gli passiamo Integer perchè in questo caso gli andiamo a passare Id
// ovvero chiave primaria, quindi si passa intager per via del valore 
// della chiave primaria, ora possiamo lasciare anche così questa interfaccia
// perchè tutti i metodo crud vengono importati direttamente da JpaRepository
// quindi qua abbiamo già findAll findById ecc, volendo possiamo aggiungere metodi
public interface StudenteRepository extends JpaRepository<Studente, Integer>{

	// i medoti base già impotati sono  find, all, By
	List<Studente> findAllByCognome(String cognome);
}
