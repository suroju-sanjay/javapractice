package librarymanagement;

public class LibraryServiceImpl implements LibraryService {

	Book[] books = new Book[2];
	int count = 0;

	@Override
	public void createBook(Book book) {
		if (count < books.length) {
			books[count] = book;
			count++;
			System.out.println("book added successfully");
		} else {
			System.out.println("sorry library is full go for another!!!!!!!!!!!!!!!!!!!!!!!");
		}

	}

	@Override
	public void updatebook(int bookid, String bookName, String author, double price, int year) {
		System.out.println("request for updating book!!");
		for(int i=0;i<count;i++) {
			if(bookid == books[i].getBookid()) {
				Book book=books[i];
				book.setBookname(bookName);
				book.setAuthor(author);
				book.setPrice(price);
				book.setYear(year);
				System.out.println("book updated successfully");
				return;
				}
			}
		}


	@Override
	public void deleteBook(int bookid) {
	System.out.println("request for delete!!!!!!!!!");
	for(int i=0;i<count;i++) {
		if(bookid==books[i].getBookid()) {
			for(int j=i;j<count-1;j++)
				books[j]=books[j+1];
			
		}
		books[count-1]=null;
		count--;
		return;
	}
	}

	@Override
	public void findBookById(int bookid) {
		System.out.println("===================================");
		System.out.println("request for finding a book by id");
		boolean flag = false;
		for (int i = 0; i < count; i++) {
			if (bookid == books[i].getBookid()) {
				books[i].displaybook();
				flag = true;
				return;
			}
		}
		if (!flag) {
			System.out.println(" book not found please provide valid bookID");
		}

		System.out.println("===================================");
	}

	@Override
	public void findAllBooks() {
		System.out.println("===================================");

		System.out.println("request for diaplay all books");
		for (int i = 0; i < count; i++) {
			Book book = books[i];
			book.displaybook();
		}
		System.out.println("===================================");
	}

}
