package com.crud.op.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.crud.op.model.Product;
import com.crud.op.repository.ProductRepository;

@Service

public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ProductRepository productRepository;

	@Override
	public List<Product> getAllProducts() {   // this will return the list of all employees to the controller
		// TODO Auto-generated method stub
		return productRepository.findAll();
	}

	@Override
	public void saveProduct(Product product) {
		this.productRepository.save(product);
		
	}
	
	@Override
	public Product getProductById(long id) {
		Optional<Product>optional = productRepository.findById(id);
		Product product = null;
		if(optional.isPresent()) {
			product = optional.get();
		} else {
			throw new RuntimeException("Product not found for id :: " + id);
		}
		return product;
	}
	
	public void deleteProductById(long id) {
		this.productRepository.deleteById(id);
	}

	@Override
	public Page<Product> findPaginated(int pageNo, int pageSize, Optional<String> sortField, Optional<String> sortDir) {
	    String sortBy = sortField.orElse("productName");
	    String direction = sortDir.orElse("asc");

	    Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name())
	            ? Sort.by(sortBy).ascending()
	            : Sort.by(sortBy).descending();

	    Pageable pageable = PageRequest.of(pageNo - 1, pageSize, sort);
	    return this.productRepository.findAll(pageable);
	}

	//@Override
/*	public Page<Employee> findPaginated(int pageNo, int pageSize, Optional<String> sortField,
			Optional<String> sortDir) {
		// TODO Auto-generated method stub
		return null;
	}*/
}
