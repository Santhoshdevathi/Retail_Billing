package com.Project.RetailBilling.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Project.RetailBilling.entity.ItemEntity;

public interface ItemRepository extends JpaRepository<ItemEntity, Long>{
	
	Optional<ItemEntity> findByItemId(String id);
	
	Integer countByCategoryId(Long id);

}
