package com.codegnan.dao;

import java.util.List;

import com.codegnan.exception.ProductNotFoundException;
import com.codegnan.model.Product;

public interface ProductDao {
	public void save(Product product);// create or save product

	public List<Product> findAll();// show all products

	public Product findById(int id) throws ProductNotFoundException;// search the product by id

	public Product update(Product product) throws ProductNotFoundException;// update the product through id

	public void deleteById(int id) throws ProductNotFoundException;// delete the product using id
}
