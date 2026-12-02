package exceptionhandling.vehicleregistration;

public class InvalidAgeForRegistrationException extends Exception{


public InvalidAgeForRegistrationException(String message) {
	super(message);
}
}
