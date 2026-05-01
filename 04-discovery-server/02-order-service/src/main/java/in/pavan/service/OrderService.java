package in.pavan.service;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.sleuth.Span;
import org.springframework.cloud.sleuth.Tracer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import com.sun.istack.FinalArrayList;

import in.pavan.dto.InventoryResponse;
import in.pavan.dto.OrderLineItemsDto;
import in.pavan.dto.OrderRequest;
import in.pavan.event.OrderPlacedEvent;
import in.pavan.model.Order;
import in.pavan.model.OrderLineItems;
import in.pavan.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class OrderService {
	
	private static final Logger log = LoggerFactory.getLogger(OrderService.class);

	@Autowired
	private OrderRepository orderRepo;
	
	@Autowired
	private WebClient.Builder webClientBuilder;
	
	private final Tracer tracer;
	
	private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;
	
	
	
	public OrderService(Tracer tracer, KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate) {
		super();
		this.tracer = tracer;
		this.kafkaTemplate = kafkaTemplate;
	}
	
	@Transactional
	public String placingOrder(OrderRequest orderRequest) {
		Order order = new Order();
		order.setOrderNumber(UUID.randomUUID().toString());
		
		List<OrderLineItems> orderLineItems = orderRequest.getOrderLineItemsDtoList()
														.stream()
														.map(orderLineItemsDto -> mapToDto(orderLineItemsDto)) //.map(this.mapToDto)) -- method reference
														.collect(Collectors.toList());
		
		
		order.setOrderLineItems(orderLineItems);
		//Call Inventory Service, and place order if product is in stock
		// Collecting List of skuCodes from order 
		List<String> skuCodes = order.getOrderLineItems().stream()
														 .map(OrderLineItems::getSkuCode) //.map(OrderLineItem -> OrderLineItem.getSkuCode())
														 .collect(Collectors.toList());
		
		log.info("Calling inventory service....");
		
		//creating span
		Span inventoryServiceLookup = tracer.nextSpan().name("InventoryServiceLookup");
		
		try(Tracer.SpanInScope spanInScope = tracer.withSpan(inventoryServiceLookup.start())) {
			
			//Call Inventory Service  and place order if product is in stock
			InventoryResponse[] inventoryResponsesArray = webClientBuilder.build().get()
			.uri("http://inventory-service/api/inventory/item", uriBuilder -> uriBuilder.queryParam("skucode", skuCodes).build())
			.retrieve()
			.bodyToMono(InventoryResponse[].class)
			.block();
			
		
			boolean allProductsInStock = Arrays.stream(inventoryResponsesArray).allMatch(inventoryResponse -> inventoryResponse.isInStock());
			
			if (allProductsInStock) {
				orderRepo.save(order);
				kafkaTemplate.send("notificationTopic",new OrderPlacedEvent(order.getOrderNumber()));
				return "Order Placed Successfully";
			} else {
				throw new IllegalArgumentException("Product is not in stock, please try again later...");
			}
			
		
			
		} finally {
			inventoryServiceLookup.end();
		}
	
	}	
	private OrderLineItems mapToDto(OrderLineItemsDto orderLineItemsDto) {
		
		OrderLineItems orderLineItems = new OrderLineItems();
		orderLineItems.setPrice(orderLineItemsDto.getPrice());
		orderLineItems.setQuantity(orderLineItemsDto.getQuantity());
		orderLineItems.setSkuCode(orderLineItemsDto.getSkuCode());
		
		return orderLineItems;
	}

}
