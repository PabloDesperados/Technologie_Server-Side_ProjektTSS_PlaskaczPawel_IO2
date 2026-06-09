package com.tss.ProjektTSS_PlaskaczPawel_IO2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.tss.entities.Patient;
import com.tss.repositories.PatientRepository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;
import org.springframework.beans.factory.annotation.Qualifier;

@SpringBootApplication
@EnableAutoConfiguration
@ComponentScan(basePackages={"com.tss"})
@EnableJpaRepositories(basePackages="com.tss.repositories")
@EnableTransactionManagement
@EntityScan(basePackages="com.tss.entities")
public class ProjektTssPlaskaczPawelIo2Application {

	public static void main(String[] args) {
		SpringApplication.run(ProjektTssPlaskaczPawelIo2Application.class, args);
	}
        
        @Bean
        public CommandLineRunner databaseInitialize(PatientRepository patientRepository, 
                @Qualifier("dataSourceAuth") DataSource dataSourceAuth){
            
            return (args) -> {
                patientRepository.save(new Patient("Jan", "Kowalski", "Kontrola po operacji serca", 101));
                patientRepository.save(new Patient("Anna", "Nowak", "Ostry bol zeba - zapalenie miazgi", 102));
                patientRepository.save(new Patient("Piotr", "Wisniewski", "Konsultacja ortopedyczna - kolano", 103));
                patientRepository.save(new Patient("Maria", "Zalewska", "Badania okresowe i recepta", 101));
                patientRepository.save(new Patient("Krzysztof", "Krawczyk", "Zapalenie krtani i strun glosowych", 104));
                patientRepository.save(new Patient("Barbara", "Mostowiak", "Problemy z cisnieniem i arytmia", 101));
                patientRepository.save(new Patient("Tomasz", "Karolak", "Zlamanie reki - do gipsowania", 103));
                patientRepository.save(new Patient("Andrzej", "Duda", "Rutynowe badania lekarskie", 102));
                patientRepository.save(new Patient("Magdalena", "Cielecka", "Bole migrenowe i nudnosci", 105));
                patientRepository.save(new Patient("Paweł", "Wilczak", "Przewlekly bol kregoslupa", 105));
                patientRepository.save(new Patient("Agnieszka", "Chylinska", "Zapalenie ucha srodkowego", 104));
                patientRepository.save(new Patient("Michał", "Szpak", "Podejrzenie anemii - skierowanie", 101));
                patientRepository.save(new Patient("Małgorzata", "Foremniak", "Konsultacja kardiologiczna", 101));
                patientRepository.save(new Patient("Jakub", "Wojewodzki", "Wybielanie i piaskowanie zebow", 102));
                patientRepository.save(new Patient("Zofia", "Nałkowska", "Reumatoidalne zapalenie stawow", 103));
                patientRepository.save(new Patient("Marcin", "Dorocinski", "Uraz stawu skokowego", 103));
                patientRepository.save(new Patient("Katarzyna", "Nosowska", "Zapalenie zatok przynosowych", 104));
                patientRepository.save(new Patient("Łukasz", "Piszczek", "Naciagniecie miesnia dwuglowego", 103));
                patientRepository.save(new Patient("Elżbieta", "Zapendowska", "Wizyta recepturowa - leki stale", 101));
                patientRepository.save(new Patient("Robert", "Lewandowski", "Badania wydolnosciowe sportowca", 101));
                patientRepository.save(new Patient("Ewa", "Farna", "Chrypka i oslabienie glosu", 104));
                patientRepository.save(new Patient("Dawid", "Podsiadło", "Kontrola ortopedyczna po sciagnieciu ortez", 103));
                patientRepository.save(new Patient("Sanah", "Jurczak", "Okresowe badanie krwi", 101));
                patientRepository.save(new Patient("Maciej", "Stuhr", "Skierowanie na przeswietlenie RTG", 103));
                patientRepository.save(new Patient("Borys", "Szyc", "Leczenie kanalowe - kontrola", 102));
                patientRepository.save(new Patient("Daria", "Zawiałow", "Alergiczne wysypki i zmiany skorne", 106));
                patientRepository.save(new Patient("Cezary", "Pazura", "Rwa kulszowa - zastrzyki", 105));
                patientRepository.save(new Patient("Artur", "Żmijewski", "Konsultacja neurologiczna", 105));
                patientRepository.save(new Patient("Edyta", "Gorniak", "Skok cisnienia tetniczego", 101));
                patientRepository.save(new Patient("Kamil", "Stoch", "Uraz kolana po ladowaniu", 103));
                patientRepository.save(new Patient("Maryla", "Rodowicz", "Kontrola znamion i przebarwien", 106));
                patientRepository.save(new Patient("Hubert", "Urbański", "Stres i chroniczne zmeczenie", 101));
                
                try (Connection conn = dataSourceAuth.getConnection();
                     Statement stmt = conn.createStatement()){
                    
                    stmt.execute("CREATE TABLE IF NOT EXISTS USERS (" +
                                 "USERNAME VARCHAR(50) PRIMARY KEY," +
                                 "PASSWORD VARCHAR(100) NOT NULL, " +
                                 "ENABLED BOOLEAN NOT NULL)");
                    
                    stmt.execute("CREATE TABLE IF NOT EXISTS AUTHORITIES(" +
                                 "USERNAME VARCHAR(50) NOT NULL, " +
                                 "AUTHORITY VARCHAR(50) NOT NULL, " +
                                 "FOREIGN KEY (USERNAME) REFERENCES USERS(USERNAME))");
                    
                    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
                    String encryptedAdminPassword = encoder.encode("tomcat");
                    String encryptedUserPassword = encoder.encode("user");
                    
                    stmt.execute("INSERT INTO USERS (USERNAME, PASSWORD, ENABLED) VALUES ('tomcat', '" + encryptedAdminPassword + "', true)");
                    stmt.execute("INSERT INTO AUTHORITIES (USERNAME, AUTHORITY) VALUES ('tomcat', 'ROLE_ADMIN')");
                    
                    stmt.execute("INSERT INTO USERS (USERNAME, PASSWORD, ENABLED) VALUES ('user', '" + encryptedUserPassword + "', true)");
                    stmt.execute("INSERT INTO AUTHORITIES (USERNAME, AUTHORITY) VALUES ('user', 'ROLE_USER')");
                } catch (Exception e) {
                    System.out.println("Baza danych autoryzacji juz istnieje lub zostala zainicjalizowana.");
                }
            };
        }
}
