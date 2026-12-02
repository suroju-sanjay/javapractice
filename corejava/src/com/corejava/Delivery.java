package com.corejava;

public class Delivery {

	public static void main(String[] args) {
		Bikedelivery b1=new Bikedelivery(101, "ganesh", 20);
		b1.calculatecharges();
		Cycledelivery c1=new Cycledelivery(202,"surya",20);
		c1.calculatecharges();
		ExpressDelivery ed1=new ExpressDelivery(303,"sai",20);
		ed1.calculatecharges();
}}
class Sanjay{
	int delid;
	String partnername;
	double distance;


	public Sanjay(int delid, String partnername, double distance) {
		super();
		this.delid = delid;
		this.partnername = partnername;
		this.distance = distance;

	}

	void calculatecharges() {
		System.out.println("delivery charge calculation");
	}

}	


class Bikedelivery extends Sanjay {

	
	public Bikedelivery(int delid, String partnername, double distance) {
		super(delid, partnername, distance);
		
	}
	@Override
	void calculatecharges() {
		double charge=distance*10;
		System.out.println("*****************bike delivery************");
		System.out.println("delivery id :"+delid);
		System.out.println("delivery partner name :"+partnername);
		System.out.println("distance :"+distance);
		System.out.println("bike delivery charge :"+charge);
	
	}
	
}
class Cycledelivery extends Sanjay{

	public Cycledelivery(int delid, String partnername, double distance) {
		super(delid, partnername, distance);
	}
	@Override
	void calculatecharges() {
		double charge=distance*5;
		System.out.println("*****************cycle delivery************");
		System.out.println("delivery id :"+delid);
		System.out.println("delivery partner name :"+partnername);
		System.out.println("distance :"+distance);
		System.out.println("bike delivery charge :"+charge);
	}	
}

class ExpressDelivery extends Sanjay{

	public ExpressDelivery(int delid, String partnername, double distance) {
		super(delid, partnername, distance);
	}
	@Override
	void calculatecharges() {
		double charge=distance*20;
		System.out.println("*****************express delivery************");
		System.out.println("delivery id :"+delid);
		System.out.println("delivery partner name :"+partnername);
		System.out.println("distance :"+distance);
		System.out.println("bike delivery charge :"+charge);
	}	
}
	
