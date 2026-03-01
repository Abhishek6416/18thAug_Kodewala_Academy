package com.amazon.order.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amazon.order.entity.OrderEntity;
import com.amazon.order.repository.OrderRepository;
import com.amazon.order.request.OrderRequest;

@Service
public class OrderService {
	
	@Autowired
	OrderRepository orderRepository;
	
	
	public String createOrder(OrderRequest orderRequest) {
		
		
		System.out.println("OrderService.createOrder()::::::::");
		
		
		OrderEntity entity=new OrderEntity();
		
		
		entity.setDescription(orderRequest.getDescription());
		entity.setName(orderRequest.getItemName());
		entity.setPrice(orderRequest.getPrice());
		entity.setQty(orderRequest.getQty());
		
		entity=orderRepository.save(entity);
		
		
		int orderId=entity.getId();
		
		if(orderId>0) {
			
			return "Order has been placed "+orderId;
		}
		
		
		
		 return "Order not placed";
	}
	
	
	 // SEARCH BY ID (BUILT-IN)
    public OrderEntity getOrderById(Integer id) {

        Optional<OrderEntity> optional = orderRepository.findById(id);

        return optional.orElse(null); // simple approach
    }
    
    // DELETE BY ID (BUILT-IN)
    public String deleteOrderById(Integer id) {

        if (orderRepository.existsById(id)) {
            orderRepository.deleteById(id);
            return "Order deleted successfully";
        }

        return "Order not found with id " + id;
    }


}
