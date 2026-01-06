package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exception.ProductNotFoundException;
import com.codegnan.factory.ConnectionFactory;
import com.codegnan.model.Product;

public class ProductDaoImpl implements ProductDao {

	@Override
	public void save(Product product) {
		String sql = "insert into product(id, name, price) values (?, ?, ?)";
		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, product.getId());
			pst.setString(2, product.getName());
			pst.setDouble(3, product.getPrice());

			int rowsAffected = pst.executeUpdate();
			if (rowsAffected == 1) {
				System.out.println("Record inserted successfully");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Product> findAll() {
		List<Product> list = new ArrayList<>();
		String sql = "select * from product";
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pst = con.prepareStatement(sql);
				ResultSet rs = pst.executeQuery()) {

			while (rs.next()) {
				list.add(new Product(rs.getInt("id"), rs.getString("name"), rs.getDouble("price")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public Product findById(int id) throws ProductNotFoundException {
		String sql = "select * from product where id=?";
		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, id);
			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				return new Product(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"));
			} else {
				throw new ProductNotFoundException("Id Not Found: " + id);
			}
		} catch (SQLException e) {
			throw new ProductNotFoundException("Database Error: " + e.getMessage());
		}
	}

	@Override
	public Product update(Product product) throws ProductNotFoundException {
		String sql = "update product set name=?, price=? where id=?";
		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setString(1, product.getName());
			pst.setDouble(2, product.getPrice());
			pst.setInt(3, product.getId());

			int rowsAffected = pst.executeUpdate();
			if (rowsAffected == 0) {
				throw new ProductNotFoundException("Id Not Found for update: " + product.getId());
			}
			System.out.println("Updated: " + product);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return product;
	}

	@Override
	public void deleteById(int id) throws ProductNotFoundException {
		String sql = "delete from product where id=?";
		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, id);
			int rowsAffected = pst.executeUpdate();

			if (rowsAffected == 0) {
				throw new ProductNotFoundException("Id Not Found for delete: " + id);
			}
			System.out.println("Deleted Id: " + id);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}