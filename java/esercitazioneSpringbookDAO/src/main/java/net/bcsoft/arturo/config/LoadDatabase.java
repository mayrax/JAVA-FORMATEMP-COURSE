package net.bcsoft.arturo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import net.bcsoft.arturo.dao.FilmDao;
import net.bcsoft.arturo.dao.PremioDao;
import net.bcsoft.arturo.model.Film;
import net.bcsoft.arturo.model.Premio;

@Configuration
public class LoadDatabase {

    private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

    @Bean
    CommandLineRunner initDatabase(FilmDao filmDao, PremioDao premioDao) {
        return args -> {
            Film vita = filmDao.save(new Film("La vita è bella", "Drammatico"));
            Film bellezza = filmDao.save(new Film("La grande bellezza", "Drammatico"));

            premioDao.save(new Premio("Oscar", "miglior film straniero", vita));
            premioDao.save(new Premio("Oscar", "miglior attore protagonista", vita));
            premioDao.save(new Premio("Golden Globe", "miglior film straniero", bellezza));

            log.info("Film: " + filmDao.findAll());
            log.info("Premi: " + premioDao.findAll());
        };
    }
}
