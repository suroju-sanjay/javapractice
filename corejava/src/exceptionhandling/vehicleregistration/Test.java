package exceptionhandling.vehicleregistration;

import java.util.Scanner;

public class Test {

	public static void main(String[] args)
			throws InvalidAgeForRegistrationException, DrivingTestNotQualifiedException, InsufficientAmountException {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("enter customer age");
			int age = sc.nextInt();
			System.out.println("enter licence number");
			String licence = sc.next();
			System.out.println("are you qualified in driving test? true/false");
			boolean qualified = sc.nextBoolean();
			System.out.println("enter registration amount");
			double amount = sc.nextDouble();
			VehicleRegistration vr = new VehicleRegistration(age, licence, qualified, amount);
			vr.validateRegistation();

		} catch (InvalidLicenseNumberException a) {
			a.printStackTrace();
		} catch (DrivingTestNotQualifiedException b) {
			b.printStackTrace();
		} catch (InsufficientAmountException c) {
			c.printStackTrace();
		} catch (InvalidAgeForRegistrationException d) {
			d.printStackTrace();
		} catch (Exception e) {
			System.out.println("invalid input.please enter valid input");
			sc.close();
		}
	}
}
