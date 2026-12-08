package com.ecom.SpringEcom.controller;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ecom.SpringEcom.model.Product;
import com.ecom.SpringEcom.service.ProductService;




@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

	@Autowired
	private ProductService service;
	
	//Fetch all Products
	@GetMapping("/products")
	public ResponseEntity<List<Product>> getProducts() {
		return new ResponseEntity<>(service.getProducts(),HttpStatus.ACCEPTED);
	}
	
	
	//Fetch Product by Id or single product Fetching
	@GetMapping("/product/{id}")
	public ResponseEntity< Optional<Product>> getProduct(@PathVariable int id)
	{
		//This thing(ResponseEntity) will not work here bcoz we are geting the data in optional so by defualt it handle it if not present and it return null
		Optional<Product> product=service.getProduct(id);
		if(product!=null)
		 return new ResponseEntity<Optional<Product>>( product,HttpStatus.ACCEPTED);
		else {
			return new ResponseEntity<Optional<Product>>(HttpStatus.NOT_FOUND);
		}
	}
	
	//Save product In DB with image
	@PostMapping("/product")
	public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile)
	{
		try {
			  Product savedProduct =service.addProduct(product,imageFile);
			  return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	//sending Image to the client
	@GetMapping("/product/{id}/image")
	public ResponseEntity<byte[]> getImageById(@PathVariable int id)
	{
		  Product product=service.getImageById(id);
		  if(product!=null)
			  return new ResponseEntity<>( product.getImageData(),HttpStatus.ACCEPTED);
		  else
			  return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	//Updateing the Productt
	@PutMapping("/product/{id}")
	public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart Product product, @RequestPart MultipartFile imageFile)
	{
		Product updateProduct=null;
		try {
			 updateProduct=service.UpdateProduct(product,imageFile);
			 return new ResponseEntity<>("Updated",HttpStatus.CREATED);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			return new ResponseEntity<> (HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@DeleteMapping("/product/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable int id)
	{
		service.deleteProduct(id);
		return new ResponseEntity<String>(HttpStatus.CREATED);
	}
	
	
	@GetMapping("/products/search")
	public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword)
	{
		List<Product> products =service.searchProducts(keyword);
		System.out.println("searching for "+keyword);
		return new ResponseEntity<>(products,HttpStatus.CREATED);
	}
	
	
	//Add products to DB Done with PostMan
//	@PostMapping("/product")
//	public String addProduct(@RequestBody Product product) {
//		service.addProduct(product);
//		return "Done";
//	}
	
//	@DeleteMapping("/product/{id}")
//	public String deleteProduct(@PathVariable int id)
//	{
//		service.deleteProduct(id);
//		return "Deleted";
//	}
	
	
	
}
