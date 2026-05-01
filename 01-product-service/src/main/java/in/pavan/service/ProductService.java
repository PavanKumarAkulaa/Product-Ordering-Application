package in.pavan.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import in.pavan.dto.ProductRequest;
import in.pavan.dto.ProductResponse;
import in.pavan.model.Product;
import in.pavan.repository.ProductRepository;

import lombok.extern.slf4j.Slf4j;
import net.bytebuddy.asm.Advice.Return;

@Service
@Slf4j
public class ProductService {

	@Autowired
	private ProductRepository productRepo;

	public void createProduct(ProductRequest productRequest) {
		Product product = Product.builder()
				.name(productRequest.getName())
				.description(productRequest.getDescription())
				.price(productRequest.getPrice())
				.build();

		productRepo.save(product);
		log.info("Product {} is saved", product.getId());

	} // above and below both methods are same

	public Product createProducts(ProductRequest productRequest) {
		Product product = new Product();
		product.setName(productRequest.getName());
		product.setDescription(productRequest.getName());
		product.setPrice(productRequest.getPrice());

		Product productDetails = productRepo.save(product);
		return productDetails;
		// log.info("Product {} is saved", product.getId());

	}

	public List<ProductResponse> getAllProductsResponse() {
		List<Product> products = productRepo.findAll();

		return products.stream().map(product1 -> mapToProductResponse(product1)).collect(Collectors.toList());
		// return
		// products.stream().map(this::mapToProductResponse).collect(Collectors.toList());
	}

	private ProductResponse mapToProductResponse(Product product) {

		/*
		 * return ProductResponse.builder() .id(product.getId())
		 * .name(product.getName()) .description(product.getDescription())
		 * .price(product.getPrice()) .build();
		 */

		ProductResponse productResponse = new ProductResponse();
		productResponse.setId(product.getId());
		productResponse.setName(product.getName());
		productResponse.setDescription(product.getDescription());
		productResponse.setPrice(product.getPrice());

		return productResponse;
	}

	public Product getProductResponses(String name) {
		return productRepo.findByName(name);
		
		/*
		 * List<Product> findByName = productRepo.findByName(name);
		 * 
		 * for (Product product : products) { ProductResponse productResponse = new
		 * ProductResponse(); productResponse.setId(product.getId());
		 * productResponse.setName(name);
		 * productResponse.setDescription(product.getDescription());
		 * productResponse.setPrice(product.getPrice()); }
		 * 
		 * System.out.println(products);
		 * 
		 * return products.stream().map(product ->
		 * product).collect(Collectors.toList());
		 */

	}

	public void deleteProduct(String id) {
		productRepo.deleteById(id);
	}
	
	public Product updateProduct(Product product, String id) {
		
		/*
		 * Product product = new Product(); product.setName(productRequest.getName());
		 * product.setDescription(productRequest.getName());
		 * product.setPrice(productRequest.getPrice());
		 * 
		 * Product productDetails = productRepo.save(product); return productDetails;
		 */
		Product productDetails = productRepo.save(product);
		return productDetails;
	}

	

}
