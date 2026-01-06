package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.ProductDao;
import com.codegnan.dao.ProductDaoImpl;
import com.codegnan.exception.ProductNotFoundException;
import com.codegnan.model.Product;

public class ProductServiceImpl implements ProductService {
	ProductDao dao=new ProductDaoImpl();
	public void addProduct(Product product) {
		dao.save(product);
	}

	public List<Product> getAllProduct(){
		return dao.findAll();
	}

	public Product getProductById(int id) throws ProductNotFoundException{
		return dao.findById(id);
	}

	public Product updateProduct(Product product) throws ProductNotFoundException{
		return dao.update(product);
	}

	public void deleteProduct(int id) throws ProductNotFoundException{
		dao.deleteById(id);
	}
}
