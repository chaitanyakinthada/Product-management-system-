package com.crud.op.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.crud.op.model.Product;

public interface ProductService {
	List<Product> getAllProducts();
	void saveProduct(Product product);
	Product getProductById(long id);
	void deleteProductById(long id);
	Page<Product> findPaginated(int pageNo, int pageSize, Optional<String> sortField, Optional<String> sortDir);
	//Page<Employee> findPaginated(int pageNo, int pageSize, String sortField, String sortDirection);

}
