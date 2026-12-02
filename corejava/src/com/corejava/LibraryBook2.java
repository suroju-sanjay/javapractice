package com.corejava;

public class LibraryBook2 {
	int BookId;
	String BookTitle;
	String AuthorName;
	int AvailableCopies;
	static String Libraryname;
	static String LibrarianName;

	void displayBookDetails() {
		System.out.println("Libraryname:" + Libraryname);
		System.out.println("LibrarianName:" + LibrarianName);

	}

	void display() {
		System.out.println("BookId:" + BookId);
		System.out.println("Booktitle:" + BookTitle);
		System.out.println("Authorname:" + AuthorName);
		System.out.println("AvailableCopies:" + AvailableCopies);

	}

	void ChangeLibrarian() {
		LibrarianName = "bhargav";
		System.out.println("LibrarianName: " + LibrarianName);
	}

	public static void main(String[] args) {
		LibraryBook2 l = new LibraryBook2();
		Libraryname = "alpha";
		LibrarianName = "surya";
		System.out.println("**********book details***************");
		l.BookId = 101;
		l.BookTitle = "shiva";
		l.AuthorName = "sanjay";
		l.AvailableCopies = 5;
		l.displayBookDetails();
		l.display();
		LibraryBook2 l2 = new LibraryBook2();
		System.out.println("**********book details***************");
		l2.BookId = 102;
		l2.BookTitle = "ganesh";
		l2.AuthorName = "dhinesh";
		l2.AvailableCopies = 20;
		l2.displayBookDetails();
		l2.ChangeLibrarian();
		l2.display();

	}

}
