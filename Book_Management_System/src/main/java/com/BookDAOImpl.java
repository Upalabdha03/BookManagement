package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BookDAOImpl implements BookDAO {
	
	Connection con = DBConnection.getConnection();

	@Override
	public void addBook(Book book) throws BookException {
		// TODO Auto-generated method stub
		
		try {
		String insert = "insert into book_system(Title,Author,Price) values(?,?,?)";
		
		 PreparedStatement ps = con.prepareStatement(insert);
		 
		 ps.setString(1, book.getTitle());
	     ps.setString(2, book.getAuthor());
	     ps.setDouble(3, book.getPrice());
	     
	     int rows = ps.executeUpdate();
	     
	     if(rows == 0)
	            throw new BookException("Book not added");

	        System.out.println("Book Added Successfully");

	    } catch (SQLException e) {
	        throw new BookException(" Error adding book");
	    }
		
	}

	@Override
	public void viewAllBooks() throws BookException {
		// TODO Auto-generated method stub
		
		 try {

	            String sql = "SELECT * FROM book_system";

	            Statement st = con.createStatement();

	            ResultSet rs = st.executeQuery(sql);

	            while (rs.next()) {

	                System.out.println(
	                        rs.getInt("BookId") + " | " +
	                        rs.getString("Title") + " | " +
	                        rs.getString("Author") + " | " +
	                        rs.getDouble("Price")
	                );
	            }

	        } catch (Exception e) {

	            throw new BookException("Error retrieving books");
	        }
		
		
		
	}

	@Override
	public void updateBookPrice(int id, String author, double price) throws BookException {
		// TODO Auto-generated method stub
		
		  try {

	            String sql = "UPDATE book_system SET Price=? WHERE BookId=? AND Author=?";

	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setDouble(1, price);
	            ps.setInt(2, id);
	            ps.setString(3, author);

	            int rows = ps.executeUpdate();

	            if (rows == 0) {
	                throw new BookException("Book not found to update");
	            }

	            System.out.println("Price Updated Successfully");

	        } catch (Exception e) {

	            throw new BookException("Error while updating book price");
	        }
	}

	@Override
	public void deleteBook(int id) throws BookException {
		// TODO Auto-generated method stub
		
		try {

            String sql = "DELETE FROM book_system WHERE BookId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new BookException("Book not found to delete");
            }

            System.out.println("Book Deleted Successfully");

        } catch (Exception e) {

            throw new BookException("Error while deleting book");
        }
		
	}

	@Override
	public void displayBookByTitle(String title) throws BookException {
		// TODO Auto-generated method stub
		
		 try {

	            String sql = "SELECT * FROM book_system WHERE Title=?";

	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setString(1, title);

	            ResultSet rs = ps.executeQuery();

	            boolean found = false;

	            while (rs.next()) {

	                found = true;

	                System.out.println(
	                        rs.getInt("BookId") + " | " +
	                        rs.getString("Title") + " | " +
	                        rs.getString("Author") + " | " +
	                        rs.getDouble("Price")
	                );
	            }

	            if (!found) {
	                throw new BookException("Book not found with given title");
	            }

	        } catch (Exception e) {

	            throw new BookException("Error retrieving book by title");
	        }
	    }
		
	}
	
	
	


