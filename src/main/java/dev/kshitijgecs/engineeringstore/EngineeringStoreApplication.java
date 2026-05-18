package dev.kshitijgecs.engineeringstore;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EngineeringStoreApplication {

    public static void main(String[] args) {

        // Configuration of dotenv -java
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        dotenv.entries().forEach((entry -> System.setProperty(
                entry.getKey(), entry.getValue()
        )));
        SpringApplication.run(EngineeringStoreApplication.class, args);
    }

}
