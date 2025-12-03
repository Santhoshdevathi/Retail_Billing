package com.Project.RetailBilling.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.Project.RetailBilling.io.CategoryRequest;
import com.Project.RetailBilling.io.CategoryResponse;

public interface CategoryService {

	
	CategoryResponse add(CategoryRequest request, MultipartFile file);
	
	List<CategoryResponse> read();
	
	void delete(String categoryId);
}
