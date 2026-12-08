package com.ecom.SpringEcom.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.SpringEcom.DTO.OrderRequest;
import com.ecom.SpringEcom.DTO.OrderResponse;
import com.ecom.SpringEcom.service.OrderService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OrderController {
	
	@Autowired
	private OrderService orderService;
	
//	@PostMapping("/orders/place")
//	public ResponseEntity<OrderResponse> place(@RequestBody OrderRequest request)
//	{
//		OrderResponse oResponse =orderService.placeOrder(request);
//		return new ResponseEntity<OrderResponse>(oResponse,HttpStatus.CREATED);
//	}
	@PostMapping("/orders/place")
	public void place(@RequestBody OrderRequest request)
	{
		orderService.placeOrder(request);
		
	}
	
	@GetMapping("/orders")
	public ResponseEntity<List<OrderResponse>> getAllOrders(){
		List<OrderResponse> orderRespsoneList =orderService.getAllOrderResponse();
		return new ResponseEntity<List<OrderResponse>>(orderRespsoneList,HttpStatus.OK);
	}
}
