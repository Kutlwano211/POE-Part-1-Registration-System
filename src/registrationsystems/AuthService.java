/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrationsystems;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class AuthService {
    private User registeredUser;

    public boolean register(String username, String password, String phoneNumber) {
        boolean usernameValid = UserValidator.isValidUsername(username);
        boolean passwordValid = UserValidator.isValidPassword(password);
        boolean phoneValid = UserValidator.isValidPhoneNumber(phoneNumber);

        if (!usernameValid) {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
        } else {
            System.out.println("Username successfully captured.");
        }

        if (!passwordValid) {
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
        } else {
            System.out.println("Password successfully captured.");
        }

        if (!phoneValid) {
            System.out.println("Phone number is not valid. Please enter a 10-digit South African number starting with 06, 07, or 08.");
        } else {
            System.out.println("Phone number successfully captured.");
        }

        return usernameValid && passwordValid && phoneValid;
    }
private boolean login(String username, String password) {
        return registeredUser != null &&
               registeredUser.getUsername().equals(username) &&
               registeredUser.getPassword().equals(password);
    }

    // Retry logic moved here
    public void loginWithRetry(Scanner scanner) {
        if (registeredUser == null) {
            System.out.println("No user is registered. Please register first.");
            return;
    }
        System.out.println("User Login");//Login validation
        int attempts = 0;
        boolean success = false;

        while (attempts < 3 && !success) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (login(username, password)) {
                System.out.println("Login successful. Welcome " + username + "!");
                success = true;
            } else {
                attempts++;
                if (attempts < 3) {
                    System.out.println("Login failed. Username or password is incorrect.");
                    System.out.println("Please try again. (" + (3 - attempts) + " attempt(s) left)\n");
                } else {
                    System.out.println("Login failed. Too many attempts. Access denied.");
                }
            }
        }
        }
        }

        



