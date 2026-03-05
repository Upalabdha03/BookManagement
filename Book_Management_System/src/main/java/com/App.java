package com;

import java.util.*;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		BookDAO dao = new BookDAOImpl();

		while (true) {

			System.out.println("-------== Book Management System ==----------");
			System.out.println("1 Add Books");
			System.out.println("2 View All Books");
			System.out.println("3 Update Book Price");
			System.out.println("4 Delete Book");
			System.out.println("5 Display Book By Title");
			System.out.println("6 Exit");

			System.out.print("Enter your choice: ");
			int ch = sc.nextInt();
			
			  try {

	                switch (ch) {

	                case 1:

	                    sc.nextLine();

	                    System.out.print("ENter book title ");
	                    String title = sc.nextLine();

	                    System.out.print("Enter Author ");
	                    String author = sc.nextLine();

	                    System.out.print("Enter book price: ");
	                    double price = sc.nextDouble();

	                    Book book = new Book(title, author, price);

	                    dao.addBook(book);

	                    break;

	                case 2:

	                    dao.viewAllBooks();

	                    break;

	                case 3:

	                    System.out.print("Enter book id ");
	                    int id = sc.nextInt();

	                    sc.nextLine();

	                    System.out.print("Enter Author name ");
	                    String a = sc.nextLine();

	                    System.out.print(" New Price ");
	                    double p = sc.nextDouble();

	                    dao.updateBookPrice(id, a, p);

	                    break;

	                case 4:

	                    System.out.print("Book id to Delete ");
	                    int deleteId = sc.nextInt();

	                    dao.deleteBook(deleteId);

	                    break;

	                case 5:

	                    sc.nextLine();

	                    System.out.print("ENter Title ");
	                    String t = sc.nextLine();

	                    dao.displayBookByTitle(t);

	                    break;

	                case 6:

	                    System.out.println("Exiting Program....");
	                    System.exit(0);

	                default:

	                    System.out.println("Invalid Choice");
	                }

	            } catch (BookException e) {

	                System.out.println("Error: " + e.getMessage());
	            }
	        }
			
			

		}
	}

