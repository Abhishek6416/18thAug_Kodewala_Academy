package com.amazon.order.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.order.entity.OrderEntity;
import com.amazon.order.request.OrderRequest;
import com.amazon.order.service.OrderService;

@RestController
@RequestMapping("/amazon")
public class OrderController {
	
	@Autowired
	OrderService orderService;
	
	
    @PostMapping("/placeOrder")
	public String placeOrder(@RequestBody OrderRequest orderRequest) {
		
		
		System.out.println("OrderController.createOrder()::::::::");
		
		String response=orderService.createOrder(orderRequest);
 
		return response;
		
	}
    
    
    // SEARCH ORDER BY ID
    @GetMapping("/getOrderById/{id}")
    public OrderEntity getOrderById(@PathVariable Integer id) {
        return orderService.getOrderById(id);
    }

    // DELETE ORDER BY ID
    @DeleteMapping("/deleteOrderById/{id}")
    public String deleteOrderById(@PathVariable Integer id) {
        return orderService.deleteOrderById(id);
    }

}
