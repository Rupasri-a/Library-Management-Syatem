package com.wipro.book.bean;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.bean.BookBean;
import com.wipro.book.service.Administrator;


@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String operation = request.getParameter("operation");

	    if (operation.equals("addBook")) {

	        String result = addBook(request);

	        if (result.equals("SUCCESS")) {
	            response.sendRedirect("Menu.html");
	        }
	        else if (result.equals("INVALID")) {
	            response.sendRedirect("Invalid.html");
	        }
	        else if (result.equals("FAILURE")) {
	            response.sendRedirect("Failure.html");
	        }
	    }

	    else if (operation.equals("Search")) {

	        String isbn = request.getParameter("isbn");
	        BookBean bookBean = viewBook(isbn);

	        if (bookBean == null) {
	            response.sendRedirect("Invalid.html");
	        }
	        else {
	            HttpSession session = request.getSession();
	            session.setAttribute("book", bookBean);
	            RequestDispatcher rd = request.getRequestDispatcher("ViewServlet");
	            rd.forward(request, response);
	        }
	    }
	}

	public String addBook(HttpServletRequest request){
		//Get form data from request object ref
		String isbn= request.getParameter("isbn");
		String bookName=request.getParameter("bookName");
		String bookType=request.getParameter("bookType");
		String authorName=request.getParameter("authorName");
		String cost=request.getParameter("cost");
		
		//Create BookBean object and assign form data 
		BookBean bookBean=new BookBean();
		bookBean.setIsbn(isbn);
		bookBean.setBookName(bookName);
		bookBean.setBookType(bookType.charAt(0));
		bookBean.setCost(Float.parseFloat(cost));
		bookBean.setAuthor(new AuthorDAO().getAuthor(authorName));
		//Invoke addBook metho of Admin class
		String result=new Administrator().addBook(bookBean);
		return result;
	}
	public BookBean viewBook(String isbn){
		return new Administrator().viewBook(isbn);
	}

}
