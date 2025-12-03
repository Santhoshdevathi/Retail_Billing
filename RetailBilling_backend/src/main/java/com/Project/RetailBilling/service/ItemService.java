package com.Project.RetailBilling.service;


import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.Project.RetailBilling.io.ItemRequest;
import com.Project.RetailBilling.io.ItemResponse;


public interface ItemService {

	ItemResponse add(ItemRequest request, MultipartFile file);
	
	List<ItemResponse> fetchItems();
	
	void deleteItem(String temId);
}
