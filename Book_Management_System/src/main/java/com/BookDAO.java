package com;
import com.Book;

	public interface BookDAO {

	    void addBook(Book book) throws BookException;

	    void viewAllBooks() throws BookException;

	    void updateBookPrice(int id,String author,double price) throws BookException;

	    void deleteBook(int id) throws BookException;

	    void displayBookByTitle(String title) throws BookException;
	}


