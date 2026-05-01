package in.pavan.rest;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import in.pavan.dto.InventoryRequest;
import in.pavan.dto.InventoryResponse;
import in.pavan.model.Inventory;
import in.pavan.service.InventoryService;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
	
	private static final Logger logger = LogManager.getLogger(InventoryController.class);
	
	@Autowired
	private InventoryService inventoryService;
	// http://localhost:9092/api/inventory/item/iphone_13,iphone_11  - pathvariable
	// http://localhost:9092/api/inventory/item?skucode=iphone_13&skucode=iphone_11 - RequestParam
	@GetMapping("/item")
	@ResponseStatus(code = HttpStatus.OK)
	public List<InventoryResponse> isInStock(@RequestParam(name = "skucode") List<String> skuCode) {
		
		return inventoryService.isItemInStock(skuCode);
	}
	
	@PostMapping("/save")
	@ResponseStatus(code = HttpStatus.CREATED)
	public Inventory inventorySave(@RequestBody InventoryRequest inventoryRequest) {
		Inventory inventory = inventoryService.saveInventory(inventoryRequest);
		logger.info("Inventory Saved Successfully.....");
		return inventory;
	}
	
	@GetMapping("/test")
	public String test() {
		return "Hello test";
	}

}
