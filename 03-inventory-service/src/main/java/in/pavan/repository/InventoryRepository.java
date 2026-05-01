package in.pavan.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import in.pavan.model.Inventory;

@Repository
@EnableJpaRepositories
public interface InventoryRepository extends JpaRepository<Inventory, Long>{

	//Optional<Inventory> findBySkuCode(List<String> skuCode);

	List<Inventory> findBySkuCodeIn(List<String> skuCode);
	
	

}
