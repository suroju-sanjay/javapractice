package Oops.Inheritence;

import java.util.Scanner;


class Payment {
	static Scanner sc = new Scanner(System.in);
	String Customername;
	int amount;

	public Payment(String customername, int amount) {
		super();
		Customername = customername;
		this.amount = amount;
	}

	void makePayment() {
		System.out.println("payment processing....");
	}
}

class Upi extends Payment {
	String upiId;

	public Upi(String customername, int amount, String upiId) {
		super(customername, amount);
		this.upiId = upiId;
	}

	@Override
	void makePayment() {
		System.out.println("\n****UPI PAYMENT****");
		if (upiId != null) {
			System.out.println("customer :" + Customername);
			System.out.println("amount :" + amount);
			System.out.println("UPI PAYMENT SUCCESSFULL.....");
		} else {
			System.out.println("INVALID UPI ID");
		}
	}
}
class CardPayments extends Payment{

	String cardnumber;
	String cvv;
	public CardPayments(String customername, int amount, String cardnumber, String cvv) {
		super(customername, amount);
		this.cardnumber = cardnumber;
		this.cvv = cvv;
	}
	@Override
	void makePayment() {
		System.out.println("****card payment****");
		if(cardnumber !=null &&	cvv !=null){
			System.out.println("customer name :"+Customername);
			System.out.println("amount "+amount);
			System.out.println("crad payment successfull");
		}else {
			System.out.println("invalid card details");
		}
	}}
	class Cash extends Payment{
		double cashgiven;

		public Cash(String customername, int amount, double cashgiven) {
			super(customername, amount);
			this.cashgiven=cashgiven;
		}
		@Override
		void makePayment() {
			System.out.println("cashpayment");
			if(cashgiven>=amount) {
				System.out.println("customer name :"+Customername);
				System.out.println("amount :"+amount);
				System.out.println("payment succesfull");
				System.out.println("balance :"+(cashgiven-amount));
			}else {
				System.out.println("insufficient balance ");
				System.out.println("required amount :"+(amount-cashgiven));
			}
		}
		
	}
	public class PaymentDemo{
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("payment system");
			System.out.println("enter customer name :");
			String name=sc.nextLine();
			System.out.println("enter amount ");
			int amount=sc.nextInt();
			System.out.println("select payment mode");
			System.out.println("1.upi");
			System.out.println("2.card");
			System.out.println("3.cash");
			System.out.println("enter your choice");
			int choice=sc.nextInt();
			Payment p=null;
			switch(choice) {
			case 1:
				sc.nextLine();
				System.out.println("enter upi id :");
				String upi=sc.nextLine();
				p=new Upi(name,amount,upi);
				break;
			case 2:
				sc.nextLine();
				System.out.println("enter your 16 digits card number");
				String card=sc.next();
				System.out.println("enter 3 digit cvv");
				String CVV=sc.next();
				p=new CardPayments(name, amount, card, CVV);
				break;
			case 3:
				System.out.println("enter cash given");
				double cash=sc.nextDouble();
				p=new Cash(name, amount, cash);
				break;
				default:
					System.out.println("invalid payment method");
				
				
			}
			if(p !=null) {
			p.makePayment();
			}
					
			sc.close();
			
		}
	}
	
	

