package re.session_05bai_03.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.session_05bai_03.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
