package com.codegnan.web;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.codegnan.exception.ProductNotFoundException;
import com.codegnan.model.Product;
import com.codegnan.service.ProductService;
import com.codegnan.service.ProductServiceImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("*.do")
public class ControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	ProductService service = new ProductServiceImpl();
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String uri = request.getRequestURI();
		response.setContentType("text/html");
		// Handle lsit.do from menu.
		if (uri.endsWith("list.do")) {
			try (PrintWriter out = response.getWriter()) {
				List<Product> products = service.getAllProduct();
				if (products == null || products.isEmpty()) {
					out.println("<h3 style='color:red align='center'>No products Found</h3>");
				} else {
					out.println("<html><body bgcolor='DDF7F3'><center><br><br>");
					out.println("<h2 style='color:green'>Product List</h2>");
					out.println("<table border='1' cellpadding='10'");
					out.println("<tr style='background-color:lightgray'>"
							+ "<th>Product ID</th><th>Name</th><th>price</th></tr>");
					for (Product p : products) {
						out.println("<tr>");
						out.println("<td>" + p.getId() + "</td>");
						out.println("<td>" + p.getName() + "</td>");
						out.println("<td>" + p.getPrice() + "</td>");
						out.println("<td>" + "<a href='edit.do?id=" + p.getId() + "'>Edit</a> | "
								+ "<form action='delete.do' method='post' style='display:inline;'>"
								+ "<input type='hidden' name='id' value='" + p.getId() + "'>"
								+ "<input type='submit' value='Delete' "
								+ "onclick=\"return confirm('Are you sure?')\">" + "</form></td>");
						out.println("</tr>");
					}
					out.println("</table></center></body></html>");
				}
			}
		} else {
			if (uri.endsWith("edit.do")) {
				int id = Integer.parseInt(request.getParameter("id"));
				Product p = null;
				try {
				    p = service.getProductById(id);
				} catch (ProductNotFoundException e) {
				    forward("/notExisted.html", request, response);
				    return;
				}

				if (p == null) {
				    forward("/notExisted.html", request, response);
				    return;
				}

				PrintWriter out = response.getWriter();
				printEditForm(out, p);

				}
			}
		}
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    response.setContentType("text/html;charset=UTF-8");
	    String uri = request.getRequestURI();

	    try {
	        if (uri.endsWith("add.do")) {
	            int id = Integer.parseInt(request.getParameter("id"));
	            String name = request.getParameter("name");
	            double price = Double.parseDouble(request.getParameter("price"));

	            Product p = new Product(id, name, price);
	            service.addProduct(p);  // addProduct is void
	            redirectToPage("added", request, response);
	            return;
	        }

	        if (uri.endsWith("search.do")) {
	            int id = Integer.parseInt(request.getParameter("id"));
	            try {
	                Product p = service.getProductById(id);  // may throw ProductNotFoundException

	                PrintWriter out = response.getWriter();
	                out.println("<html><body bgcolor='DDF7E3'><center><br><br><table border='1'>");
	                out.println("<tr><td>Product ID</td><td>" + p.getId() + "</td></tr>");
	                out.println("<tr><td>Product Name</td><td>" + p.getName() + "</td></tr>");
	                out.println("<tr><td>Price</td><td>" + p.getPrice() + "</td></tr>");
	                out.println("</table></center></body></html>");
	            } catch (ProductNotFoundException e) {
	                forward("/notexisted.html", request, response);
	            }
	            return;
	        }

	        if (uri.endsWith("delete.do")) {
	            int id = Integer.parseInt(request.getParameter("id"));
	            try {
	                service.deleteProduct(id);  // deleteProduct is void
	                redirectToPage("deleted", request, response);
	            } catch (ProductNotFoundException e) {
	                forward("/notexisted.html", request, response);
	            }
	            return;
	        }

	        if (uri.endsWith("update.do")) {
	            int id = Integer.parseInt(request.getParameter("id"));
	            String name = request.getParameter("name");
	            double price = Double.parseDouble(request.getParameter("price"));

	            Product p = new Product(id, name, price);
	            try {
	                service.updateProduct(p);  // updateProduct is void
	                redirectToPage("updated", request, response);
	            } catch (ProductNotFoundException e) {
	                forward("/notexisted.html", request, response);
	            }
	            return;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        PrintWriter out = response.getWriter();
	        out.println("<h3 style='color:red'>Error Occurred : " + e.getMessage() + "</h3>");
	    }
	}


	private void printEditForm(PrintWriter out, Product p) {
	    out.println("<html><body bgcolor='FAF1E4'><center>");
	    out.println("<h2 style='color:blue'>Edit Product</h2>");
	    out.println("<form action='update.do' method='post'>");
	    out.println("<table>");

	    // Product ID (readonly)
	    out.println("<tr><td>Product ID:</td><td><input type='text' name='id' value='"
	            + p.getId() + "' readonly></td></tr>");

	    // Product Name
	    out.println("<tr><td>Product Name:</td><td><input type='text' name='name' value='"
	            + p.getName() + "'></td></tr>");

	    // Product Price
	    out.println("<tr><td>Price:</td><td><input type='text' name='price' value='"
	            + p.getPrice() + "'></td></tr>");

	    // Submit button
	    out.println("<tr><td colspan='2' align='center'><input type='submit' value='Update'></td></tr>");

	    out.println("</table></form></center></body></html>");
	}

	private void redirectToPage(String status, HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		switch (status.toLowerCase()) {
		case "success" -> forward("/success.html", request, response);
		case "failure" -> forward("/failure.html", request, response);
		case "existed" -> forward("/existed.html", request, response);
		default -> forward("error.html", request, response);
		}
	}
	private void forward(String page, HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher rd = request.getRequestDispatcher(page);
		rd.forward(request, response);
	}
}
