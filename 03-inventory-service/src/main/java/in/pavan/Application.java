package in.pavan;

import org.aspectj.weaver.patterns.ArgsAnnotationPointcut;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.context.annotation.Bean;

import in.pavan.model.Inventory;
import in.pavan.repository.InventoryRepository;

@EnableEurekaClient
@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	
	/*
	 * @Bean public CommandLineRunner loadData(InventoryRepository
	 * inventoryRepository) { return args -> { Inventory inventory = new
	 * Inventory("iphone_13", 100); //inventory.setSkuCode("iphone_13");
	 * //inventory.setQuantity(100);
	 * 
	 * 
	 * Inventory inventory1 = new Inventory("iphone_12",50);
	 * //inventory.setSkuCode("iphone_12"); //inventory.setQuantity(50);
	 * 
	 * Inventory inventory2 = new Inventory("iphone_11",0);
	 * //inventory.setSkuCode("iphone_11"); //inventory.setQuantity(0);
	 * 
	 * 
	 * inventoryRepository.save(inventory); inventoryRepository.save(inventory1);
	 * inventoryRepository.save(inventory2);
	 * 
	 * }; }
	 */

}
