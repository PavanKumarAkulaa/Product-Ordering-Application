package in.pavan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;

import in.pavan.dto.ProductRequest;
import in.pavan.model.Product;
import in.pavan.service.ProductService;

//@SpringBootTest
@WebMvcTest(value = ProductControllerTest.class)
public class ProductControllerTest {
	
	@MockBean
	private ProductService productService;
	
	@Autowired
	private MockMvc mocMvc;
	
	@Test
	public void saveProductTest() throws Exception{
		when(productService.createProducts(ArgumentMatchers.any())).thenReturn(null);
		
		//Product product = new Product("63d290e1f843211e5c57dbc6", "Realme", "Realme 8 mobile", 6000);
		//ProductRequest product = new ProductRequest("Iphone 13", "Iphone 13 mobile", 1000);
		ProductRequest productRequest = getProductRequest();
		
		ObjectMapper mapper = new ObjectMapper();
		String productJson = mapper.writeValueAsString(productRequest);
		
		MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/api/product/save")
							  .contentType(MediaType.APPLICATION_JSON)
							  .content(productJson);
		
		ResultActions perform = mocMvc.perform(requestBuilder);
		
		MvcResult andReturn = perform.andReturn();
		
		MockHttpServletResponse response = andReturn.getResponse();
		
		int status = response.getStatus();
		
		assertEquals(201, status);
	}
	
	
	private ProductRequest getProductRequest() {
		ProductRequest product = new ProductRequest();
		product.setName("Iphone 13");
		product.setDescription("Iphone 13 mobile");
		product.setPrice(BigDecimal.valueOf(1200));
		
		return product;
		
	}
	
	

}
