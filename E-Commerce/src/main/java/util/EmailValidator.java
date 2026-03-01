package util;

import java.util.regex.Pattern;

public class EmailValidator {
	
	public static boolean isValid(String email) {
		return Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", email);
		}

}
