package com.ecom.SpringEcom.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.SpringEcom.DTO.OrderItemRequest;
import com.ecom.SpringEcom.DTO.OrderItemResponse;
import com.ecom.SpringEcom.DTO.OrderRequest;
import com.ecom.SpringEcom.DTO.OrderResponse;
import com.ecom.SpringEcom.model.Order;
import com.ecom.SpringEcom.model.OrderItem;
import com.ecom.SpringEcom.model.Product;
import com.ecom.SpringEcom.repo.OrderRepo;
import com.ecom.SpringEcom.repo.ProductRepo;

@Service
public class OrderService {
	@Autowired
	private ProductRepo productRepo;
	@Autowired
	private OrderRepo orderRepo;

	public void placeOrder(OrderRequest request) {
		// TODO Auto-generated method stub
		 Order orders = new Order();
	    String orderId = "ORD" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
	    orders.setOrderId(orderId);
		orders.setCustomerName(request.customerName());
		orders.setEmail(request.email());
		orders.setStatus("Placed");
		orders.setOrderDate(LocalDate.now());
		
		List<OrderItem> items=new ArrayList<OrderItem>();
		
		for(OrderItemRequest reqItem: request.items())
		{
			Product product=productRepo.findById(reqItem.productId())
					.orElseThrow(() -> new RuntimeException("Not Found"));
			product.setStockQuantity(product.getStockQuantity()-reqItem.quantity());
			productRepo.save(product);
			
			OrderItem item = new OrderItem();
			item.setProduct(product);
			item.setQuantity(reqItem.quantity());
			item.setTotalPrice(product.getPrice().multiply(BigDecimal.valueOf(reqItem.quantity())));
			item.setOrder(orders);
			items.add(item);
		}
		orders.setOrderItems(items);
		Order saveOrder =orderRepo.save(orders);
		
		//List<OrderResponse> itemResponses= new ArrayList<>();
//		for(OrderItem item : orders.getOrderItems())
//		{
//			OrderItemResponse orderItemResponse=new OrderItemResponse(
//					item.getProduct().getName(),
//					item.getQuantity(),
//					item.getTotalPrice()
//			);
//			
//			
//		}
//		 List<OrderItemResponse> itemResponses1 = new ArrayList<>();
//	        for (OrderItem item : orders.getOrderItems()) {
//	            OrderItemResponse orderItemResponse = new OrderItemResponse(
//	                    item.getProduct().getName(),
//	                    item.getQuantity(),
//	                    item.getTotalPrice()
//	            );
//	            itemResponses1.add(orderItemResponse);
//	        }
//	        
//	        OrderResponse orderRespons= new OrderResponse(
//	        		saveOrder.getOrderId(),
//	        		saveOrder.getCustomerName(),
//	        		saveOrder.getEmail(),
//	        		saveOrder.getStatus(),
//	        		saveOrder.getOrderDate(),
//	        		itemResponses1
//	        		);
	        
	
		//Above logic will get the all thata from clint
		//And we will set the all the data to the order table 
		//in that it also send the list of item list we have fetch that item and set that item into it
		
		//return orderRespons;
	}

	public List<OrderResponse> getAllOrderResponse() {
		// TODO Auto-generated method stub
		List<Order> orders=orderRepo.findAll();
	       List<OrderResponse> orderResponses = new ArrayList<>();

	        for (Order order : orders) {


	            List<OrderItemResponse> itemResponses = new ArrayList<>();

	            for(OrderItem item : order.getOrderItems()) {
	                OrderItemResponse orderItemResponse = new OrderItemResponse(
	                        item.getProduct().getName(),
	                        item.getQuantity(),
	                        item.getTotalPrice()
	                );
	                itemResponses.add(orderItemResponse);

	            }
	            OrderResponse orderResponse = new OrderResponse(
	                    order.getOrderId(),
	                    order.getCustomerName(),
	                    order.getEmail(),
	                    order.getStatus(),
	                    order.getOrderDate(),
	                    itemResponses
	            );
	            orderResponses.add(orderResponse);
	            
		}
	        return orderResponses;
	}

}
