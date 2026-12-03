package librarymanagement;

public interface LibraryService {
	void createBook(Book book);
	void updatebook(int bookid,String bookName,String author,double price,int year);
	void deleteBook(int bookid);
	void findBookById(int bookid);
	void findAllBooks();
}
