package com.ecom.SpringEcom.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecom.SpringEcom.model.Product;
import com.ecom.SpringEcom.repo.ProductRepo;

@Service
public class ProductService {

	@Autowired
	private ProductRepo repo;
	
	public List<Product> getProducts() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	
	public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
		product.setImageName(imageFile.getOriginalFilename());
		product.setImageType(imageFile.getContentType());
		product.setImageData(imageFile.getBytes());
		return repo.save(product);
	}


	public void deleteProduct(int id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
		
	}


	public Optional<Product> getProduct(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id);
	}


	public Product getImageById(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}


	public Product UpdateProduct(Product product, MultipartFile image) throws IOException {
		// TODO Auto-generated method stub
		product.setImageName(image.getOriginalFilename());
		product.setImageType(image.getContentType());
		product.setImageData(image.getBytes());
		return repo.save(product);
	}





	public List<Product> searchProducts(String keyword) {
		// TODO Auto-generated method stub
		return repo.searchProducts(keyword);
	}

}
