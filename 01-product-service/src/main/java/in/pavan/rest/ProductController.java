package in.pavan.rest;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import in.pavan.dto.ProductRequest;
import in.pavan.dto.ProductResponse;
import in.pavan.model.Product;
import in.pavan.repository.ProductRepository;
import in.pavan.service.ProductService;

@RestController
@RequestMapping("/api/product")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	
	@PostMapping("/save")
	@ResponseStatus(HttpStatus.CREATED)
	public Product savesProduct(@RequestBody ProductRequest productRequest) {
		return productService.createProducts(productRequest);
	}
	
	@GetMapping("/get")
	@ResponseStatus(code = HttpStatus.OK)
	public List<ProductResponse> getAllProducts(){
		return productService.getAllProductsResponse();
	}
	
	@GetMapping("/getbyname/{name}")
	@ResponseStatus(code = HttpStatus.OK)
	public Product getProductResponsesByPrice(@PathVariable(name = "name") String name){
		return productService.getProductResponses(name);
	}
	
	@DeleteMapping("/delete/{id}")
	@ResponseStatus(code = HttpStatus.OK)
	public String deleteProductById(@PathVariable String id) {
		productService.deleteProduct(id);
		return "Product Deleted with Id : " + id;
	}
	
	@PutMapping("/update/{id}")
	@ResponseStatus(code = HttpStatus.CREATED)
	public String updatingProduct(@RequestBody Product product, @PathVariable String id) {
		 productService.updateProduct(product, id);
		 return "Product Updated successfully: " + product;
		
	}

}
