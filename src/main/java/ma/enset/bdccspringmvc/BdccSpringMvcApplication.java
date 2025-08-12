package ma.enset.bdccspringmvc;

import ma.enset.bdccspringmvc.entities.Product;
import ma.enset.bdccspringmvc.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;

//@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})

@SpringBootApplication
public class BdccSpringMvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(BdccSpringMvcApplication.class, args);
    }
    @Bean
    public CommandLineRunner star(ProductRepository productRepository ){
        return args -> {
            productRepository.save(Product.builder()
                    .name("computer")
                    .price(5400)
                    .quantity(12)
                    .build());
            productRepository.save(Product.builder()
                    .name("Printer")
                    .price(1200)
                    .quantity(11)
                    .build());
            productRepository.save(Product.builder()
                    .name("Smart Phone")
                    .price(12000)
                    .quantity(33)
                    .build());
            productRepository.findAll().forEach(product ->
                    System.out.println(product.toString()));
        };
    }

}
