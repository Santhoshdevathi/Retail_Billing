package com.Project.RetailBilling.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Project.RetailBilling.entity.OrderItemEntity;

public interface OrderItemEntityRepository extends JpaRepository<OrderItemEntity, Long>{
	

}
