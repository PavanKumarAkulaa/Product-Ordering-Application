package in.pavan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.pavan.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long>{
	

}
