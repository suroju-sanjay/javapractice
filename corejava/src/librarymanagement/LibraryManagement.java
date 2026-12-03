package librarymanagement;

import java.util.Scanner;

public class LibraryManagement {

	public static void main(String[] args) {
		System.out.println("start using our app!!!!!");
		Scanner sc = new Scanner(System.in);
		LibraryService libraryService = new LibraryServiceImpl();
		boolean flag = true;
		while (flag) {
			System.out.println("1.create book");
			System.out.println("2.update book");
			System.out.println("3.delete book");
			System.out.println("4.find by book id");
			System.out.println("5.display all books");
			System.out.println("6.exit");
			System.out.println("choose any service btw(1-6)");
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				System.out.println("enter book id");
				int bookid = sc.nextInt();
				System.out.println("enter book name");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.println("enter book author");
				String author = sc.nextLine();
				System.out.println("enter pprice");
				double price = sc.nextDouble();
				System.out.println("enter year");
				int year = sc.nextInt();

				Book book = new Book(bookid, name, author, price, year);
				libraryService.createBook(book);
				break;
			}
			case 2: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				System.out.println("enter book name");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.println("enter book author");
				String aothor = sc.nextLine();
				System.out.println("enter price");
				double price = sc.nextDouble();
				System.out.println("enter year");
				int year = sc.nextInt();

				libraryService.updatebook(bookId, name, aothor, price, year);
				break;
			}
			case 3: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				libraryService.deleteBook(bookId);
				break;
			}
			case 4: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				libraryService.findBookById(bookId);
				break;
			}
			case 5: {
				libraryService.findAllBooks();
				break;
			}
			case 6: {
				System.out.println("Thanks for coming visit again");
				flag = false;
				break;
			}
			default:
				System.out.println("Invalid choice choose again");
				break;
			}
		}
	}
}