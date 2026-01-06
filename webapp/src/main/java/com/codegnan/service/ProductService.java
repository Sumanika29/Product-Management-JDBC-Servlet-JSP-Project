package com.codegnan.service;

import java.util.List;

import com.codegnan.exception.ProductNotFoundException;
import com.codegnan.model.Product;

public interface ProductService {
	public void addProduct(Product product);

	public List<Product> getAllProduct();

	public Product getProductById(int id) throws ProductNotFoundException;

	public Product updateProduct(Product product) throws ProductNotFoundException;

	public void deleteProduct(int id) throws ProductNotFoundException;

}
