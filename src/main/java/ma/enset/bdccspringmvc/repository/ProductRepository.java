package ma.enset.bdccspringmvc.repository;
import ma.enset.bdccspringmvc.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainsIgnoreCase(String keyword);

}