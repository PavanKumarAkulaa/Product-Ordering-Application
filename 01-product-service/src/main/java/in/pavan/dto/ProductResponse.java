package in.pavan.dto;

import java.math.BigDecimal;

import org.springframework.aop.IntroductionAdvisor;
import org.springframework.data.annotation.Id;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {

	@Id
	private String id;
	
	private String name;
	
	private String description;
	
	private BigDecimal price;
}
