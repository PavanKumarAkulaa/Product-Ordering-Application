package in.pavan.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import in.pavan.model.Product;

@Repository
public interface ProductRepository extends MongoRepository<Product, String>{
	
	List<Product> findByPrice(BigDecimal price);
	
	Product findByName(String name);
	

}
