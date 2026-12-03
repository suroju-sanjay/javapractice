package librarymanagement;

public class Book {
private int bookid;
private String bookname;
private String author;
private double price;
private int year;


public void displaybook() {

    System.out.println("Book Details:");
    System.out.println("Book ID   : " + bookid);
    System.out.println("Book Name : " + bookname);
    System.out.println("Author    : " + author);
    System.out.println("Price     : " + price);
    System.out.println("Year      : " + year);

}

public Book(int bookid, String bookname, String author, double price, int year) {
	super();
	this.bookid = bookid;
	this.bookname = bookname;
	this.author = author;
	this.price = price;
	this.year = year;
}
public Book() {
	
}


public int getBookid() {
	return bookid;
}


public void setBookid(int bookid) {
	this.bookid = bookid;
}


public String getBookname() {
	return bookname;
}


public void setBookname(String bookname) {
	this.bookname = bookname;
}


public String getAuthor() {
	return author;
}


public void setAuthor(String author) {
	this.author = author;
}


public double getPrice() {
	return price;
}


public void setPrice(double price) {
	this.price = price;
}


public int getYear() {
	return year;
}


public void setYear(int year) {
	this.year = year;
}

}
