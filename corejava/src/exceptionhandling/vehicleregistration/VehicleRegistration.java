package exceptionhandling.vehicleregistration;

public class VehicleRegistration {
	int customerage;
	String licensenumber;
	boolean isDriveTestQualified;
	double amount;
	public VehicleRegistration(int customerage, String licensenumber, boolean isDriveTestQualified, double amount) {
		super();
		this.customerage = customerage;
		this.licensenumber = licensenumber;
		this.isDriveTestQualified = isDriveTestQualified;
		this.amount = amount;
	}
	public void validateRegistation() 
	throws InvalidLicenseNumberException,
	InvalidAgeForRegistrationException,DrivingTestNotQualifiedException,InsufficientAmountException{
		if(licensenumber==null || licensenumber.length()<8) {
			throw new InvalidLicenseNumberException("licence number must contain 8 letters");
		}if(customerage<18) {
			throw new InvalidAgeForRegistrationException("age must be greater than 18");
		}if(!isDriveTestQualified) {
			throw new DrivingTestNotQualifiedException("customer is not qualified in driving test");
		}if(amount<1800) {
			throw new InsufficientAmountException("amount must be greather than 1800");
		}
		System.out.println("registration succesfull");
	}
}
