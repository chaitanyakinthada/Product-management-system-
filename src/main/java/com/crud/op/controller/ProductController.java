package com.crud.op.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.crud.op.model.Product;
import com.crud.op.service.ProductService;

@Controller
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	//display list of products
	@GetMapping("/")
	public String viewHomePage(Model model) {
		//model.addAttribute("listProducts", productService.getAllProducts());
		//return "index";
		return findPaginated(1, Optional.of("productName"), Optional.of("asc"),model);
	}
	
	@GetMapping("/showNewProductForm")
	public String showNewProductForm(Model model) {
		Product product = new Product();
		model.addAttribute("product", product);
		return "new_product";
	}
	
	@PostMapping("/saveProduct")
	public String saveProduct(@ModelAttribute("product") Product product) {
		// save employee to database
		productService.saveProduct(product);
		return "redirect:/";
	}
	
	@GetMapping("/showFormForUpdate/{id}")
	public String showFormForUpdate(@PathVariable (value = "id") long id, Model model) {
		// get product from the service
		Product product = productService.getProductById(id);
		
		//set employee as a model attribute to pre-populate the form
		model.addAttribute("product", product);
		return "update_product";
	}
	
	@GetMapping("/deleteProduct/{id}")
	public String deleteProduct(@PathVariable (value = "id")long id) {
		//call delete employee method
		
		this.productService.deleteProductById(id);
		return "redirect:/";
	}
	
	@GetMapping("/page/{pageNo}")
	public String findPaginated(@PathVariable(value = "pageNo") int pageNo,
	                            @RequestParam(value = "sortField", required = false) Optional<String> sortField,
	                            @RequestParam(value = "sortDir", required = false) Optional<String> sortDir,
	                            Model model) {

	    int pageSize = 4;

	    String sortFieldValue = sortField.orElse("productName");
	    String sortDirValue = sortDir.orElse("asc");

	    Page<Product> page = productService.findPaginated(pageNo, pageSize, Optional.of(sortFieldValue), Optional.of(sortDirValue));
	    List<Product> listProducts = page.getContent();

	    model.addAttribute("currentPage", pageNo);
	    model.addAttribute("totalPages", page.getTotalPages());
	    model.addAttribute("totalItems", page.getTotalElements());
	    model.addAttribute("sortField", sortFieldValue);
	    model.addAttribute("sortDir", sortDirValue);
	    model.addAttribute("reverseSortDir", sortDirValue.equals("asc") ? "desc" : "asc");
	    model.addAttribute("listProducts", listProducts);

	    return "index";
	}


}
