package ma.enset.springmvc;

import ma.enset.springmvc.entities.Product;
import ma.enset.springmvc.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TpSpringMvcSpringSecurityApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpSpringMvcSpringSecurityApplication.class, args);
    }

    // ── Données de test ────────────────────────────────────────────────────
    @Bean
    CommandLineRunner commandLineRunner(ProductRepository repo) {
        return args -> {
            repo.save(Product.builder().name("Laptop Dell XPS").price(12999.99).quantity(10).build());
            repo.save(Product.builder().name("Souris Logitech MX").price(499.00).quantity(50).build());
            repo.save(Product.builder().name("Clavier Mécanique").price(750.00).quantity(30).build());
            repo.save(Product.builder().name("Écran Samsung 27\"").price(3200.00).quantity(15).build());
            repo.save(Product.builder().name("Casque Sony WH-1000XM5").price(2500.00).quantity(20).build());
            repo.save(Product.builder().name("Webcam Logitech C920").price(600.00).quantity(40).build());
            repo.save(Product.builder().name("Disque SSD 1To").price(900.00).quantity(60).build());
            repo.save(Product.builder().name("Hub USB-C 7 ports").price(350.00).quantity(25).build());
        };
    }
}