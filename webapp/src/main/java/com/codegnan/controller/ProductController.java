package com.codegnan.controller;

import com.codegnan.model.Product;
import com.codegnan.service.ProductService;
import com.codegnan.service.ProductServiceImpl;

public class ProductController {


	public static void main(String[] args) {
		ProductService service=new ProductServiceImpl();
		service.addProduct(new Product(1,"phone",50000));
		service.addProduct(new Product(2,"laptop",75000));
		service.addProduct(new Product(3,"watch",2000));
		System.out.println("products successfully inserted");
	}

}

