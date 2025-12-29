package exception;

public class NegativeAgeException extends RuntimeException{
	public NegativeAgeException() {
		super("Age cannot be negative");
	}
}
