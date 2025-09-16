/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrationsystems;

/**
 *
 * @author RC_Student_lab
 */
public class UserValidator {
    public static boolean isValidUsername(String username) {//Check if username is correct
        return username.contains("_") && username.length() <= 5;
    }

    public static boolean isValidPassword(String password) {//valid if password is correct or not
        boolean hasUpperCase = !password.equals(password.toLowerCase());
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecialChar = password.matches(".*[!@#$%^&*()_+=<>?/{}~|].*");
        boolean isLongEnough = password.length() >= 8;

        return hasUpperCase && hasDigit && hasSpecialChar && isLongEnough;
    }

    public static boolean isValidPhoneNumber(String phoneNumber) {//phone number validation
        return phoneNumber.matches("^0[6-8][0-9]{8}$");
    }
}

