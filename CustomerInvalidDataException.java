package org.bank.exception;

public class CustomerInvalidDataException extends RuntimeException {
	private String exception;

	public CustomerInvalidDataException(String message) {
		super();
		this.exception=message;
	}

	@Override
	public String toString() {
		return "CustomerInvalidDataException [exception=" + exception + "]";
	}
	

	@Override
	public String getMessage() {	
		return exception;
	}

	public String getException() {
		return exception;
	}

	public void setException(String exception) {
		this.exception = exception;
	}
	

}
