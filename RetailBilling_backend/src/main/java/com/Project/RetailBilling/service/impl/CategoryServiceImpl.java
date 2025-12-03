package com.Project.RetailBilling.service.impl;

import java.io.File;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.Project.RetailBilling.entity.CategoryEntity;
import com.Project.RetailBilling.io.CategoryRequest;
import com.Project.RetailBilling.io.CategoryResponse;
import com.Project.RetailBilling.repository.CategoryRepository;
import com.Project.RetailBilling.repository.ItemRepository;
import com.Project.RetailBilling.service.CategoryService;


import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{
	
	private final CategoryRepository categoryRepository;
	private final ItemRepository itemRespository;
	
	@Override
	public CategoryResponse add(CategoryRequest request, MultipartFile file) {
		try {
//			String url = "D:/RetailBilling/RetailBilling_frontend/public/images/" + file.getOriginalFilename();
//			File dest = new File(url);
//			file.transferTo(dest);
			
			String fileName = UUID.randomUUID().toString()+"."+StringUtils.getFilenameExtension(file.getOriginalFilename());
			Path uploadPath =  Paths.get("uploads").toAbsolutePath().normalize();
			Files.createDirectories(uploadPath);
			Path targetLocation = uploadPath.resolve(fileName);
			Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
			String imgUrl = "http://localhost:8080/api/uploads/" + fileName;
			
			
			CategoryEntity newCategory = converToEntity(request);
			newCategory.setImgUrl(imgUrl);
			newCategory = categoryRepository.save(newCategory);
			return convertToResponse(newCategory);
			
		}
		catch(IOException e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Exception occured while uploading the file: " + e.getMessage());
		}
		
		
	}

	private CategoryResponse convertToResponse(CategoryEntity newCategory) {
		Integer itemsCount = itemRespository.countByCategoryId(newCategory.getId());
		return CategoryResponse.builder()
			.categoryId(newCategory.getCategoryId())
			.name(newCategory.getName())
			.description(newCategory.getDescription())
			.bgColor(newCategory.getBgColor())
			.imgUrl(newCategory.getImgUrl())
			.createdAt(newCategory.getCreatedAt())
			.updatedAt(newCategory.getUpdatedAt())
			.items(itemsCount)
			.build();
	}

	private CategoryEntity converToEntity(CategoryRequest request) {
		
		return CategoryEntity.builder()
				.categoryId(UUID.randomUUID().toString())
				.name(request.getName())
				.description(request.getDescription())
				.bgColor(request.getBgColor())
				.build();
	}

	@Override
	public List<CategoryResponse> read() {
		return categoryRepository.findAll()
			.stream()
			.map(categoryEntity -> convertToResponse(categoryEntity))
			.collect(Collectors.toList());
	}

	@Override
	public void delete(String categoryId) {
		
		CategoryEntity existingCategory = categoryRepository.findByCategoryId(categoryId)
			.orElseThrow(()-> new RuntimeException("Category not found: " + categoryId));
//		String url = existingCategory.getImgUrl();
//		File file = new File(url);
//		file.delete();
		
		String imgUrl = existingCategory.getImgUrl();
		String fileName = imgUrl.substring(imgUrl.lastIndexOf("/")+1);
		Path uploadPath =  Paths.get("uploads").toAbsolutePath().normalize();
		Path filePath = uploadPath.resolve(fileName);
		try {
			Files.deleteIfExists(filePath);
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		categoryRepository.delete(existingCategory);
		
	}

	
}
