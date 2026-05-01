package in.pavan.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import in.pavan.dto.InventoryRequest;
import in.pavan.dto.InventoryResponse;
import in.pavan.model.Inventory;
import in.pavan.repository.InventoryRepository;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class InventoryService {
	
	private static final Logger log = LoggerFactory.getLogger(InventoryService.class);
	
	@Autowired
	private InventoryRepository inventoryRepo;
	
	@Transactional(readOnly = true)
	public List<InventoryResponse> isItemInStock(List<String> skuCode) {
		log.info("Checking Inventory...");
		log.info("Wait Started");
		
		try {
			Thread.sleep(0);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		log.info("Wait Ended");
		//List<Inventory> findBySkuCodeIn = inventoryRepo.findBySkuCodeIn(skuCode));
		return inventoryRepo.findBySkuCodeIn(skuCode)
				.stream()
				.map(inventory1 -> mapToInventoryResponse(inventory1))
				.collect(Collectors.toList());
		
		
	}

	private InventoryResponse mapToInventoryResponse(Inventory inventory) {
		
		InventoryResponse inventoryResponse = new InventoryResponse();
		inventoryResponse.setSkuCode(inventory.getSkuCode());
		inventoryResponse.setInStock(inventory.getQuantity() > 0);
		return inventoryResponse;
	}
	
	// otherway to write
	/*
	 * @Transactional(readOnly = true)
	 * public List<InventoryResponse> isItemInStock(List<String> skuCode) { 
	 * log.info("Checking Inventory...");
	 * return inventoryRepo.findBySkuCodeIn(skuCode)
	 *                     .stream()
	 *                     .map(inventory -> InventoryResponse.builder() 
	 *                                                        .skuCode(inventory.getSkuCode())
	 *                                                        .isInStock(inventory.getQuantity() > 0)
	 *                                                        .build())
	 *                                                        .collect(Collectors.toList());
	 *          }
	 */
	
	public Inventory saveInventory(InventoryRequest inventoryRequest) {
		Inventory inventory = new Inventory();
		inventory.setSkuCode(inventoryRequest.getSkuCode());
		inventory.setQuantity(inventoryRequest.getQuantity());
		
		log.info("Saving Inventory.....");
		return inventoryRepo.save(inventory);
		
	}

}
