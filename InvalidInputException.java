package com.wipro.payroll.util;

public class InvalidInputException extends Exception {
	private static final long serialVersionUID = 1L;

	public InvalidInputException() {
        super("INVALID INPUT");
    }

    @Override
    public String toString() {
        return "INVALID INPUT";
    }
}