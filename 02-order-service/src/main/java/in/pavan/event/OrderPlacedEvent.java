package in.pavan.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


// This is for Kafka Configs
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderPlacedEvent {
	
	private String orderNumberString;

	public String getOrderNumberString() {
		return orderNumberString;
	}

	public void setOrderNumberString(String orderNumberString) {
		this.orderNumberString = orderNumberString;
	}

	public OrderPlacedEvent(String orderNumberString) {
		super();
		this.orderNumberString = orderNumberString;
	}

	
	
}
