package com.corejava;

public class Movie {
int MovieId;
String Moviename;
String HeroName;
int AvailableSeats;
static String theatrename;
static String managerName;

void displayMovieDetails() {
	System.out.println("*******Movie Details*******");
	System.out.println("Movie id: "+MovieId);
	System.out.println("miovie name: "+Moviename);
	System.out.println("heroName:"+HeroName);
	System.out.println("Available seats: "+AvailableSeats);
}
void bookseat(int numberofseats) {
	if (numberofseats <= AvailableSeats){
		AvailableSeats = AvailableSeats - numberofseats;
	}else{
		System.out.println("seats not available");
	}
}
void displaytheaterDetails() {
	System.out.println("theatreName: "+theatrename);
	System.out.println("theatrename: "+managerName);

}
void changemanagername(String newmanagername) {
	managerName=newmanagername;
	
}
	public static void main(String[] args) {
		theatrename="pvr";
		managerName="ramesh";
		
		Movie m1=new Movie();
		m1.MovieId=101;
		m1.Moviename="irumudi";
		m1.HeroName="raviteja";
		m1.AvailableSeats=100;
		
		Movie m2=new Movie();
		m2.MovieId=202;
		m2.Moviename="devara";
		m2.HeroName="n.t.r'";
		m2.AvailableSeats=300;
		m1.displayMovieDetails();
		m2.displayMovieDetails();
		m1.bookseat(400);
		m2.bookseat(1);
		System.out.println("after booking");
		m1.displayMovieDetails();
		m2.displayMovieDetails();


		m1.displaytheaterDetails();
		
		m1.changemanagername("suresh");
		m1.MovieId=101;
		m1.Moviename="irumudi";
		m1.HeroName="raviteja";
		m1.AvailableSeats=100;
		m1.displayMovieDetails();
		m1.displaytheaterDetails();
	}

}
