/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrationsystems;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class RegistrationSystems {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthService authService = new AuthService();
        System.out.println("Welcome to the RegistrationSystem");
        System.out.println("=================================");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println("Enter you choice"); 
        
        int option = scanner.nextInt();
        scanner.nextLine(); // Clear the newline character
        
        switch (option) {
           
        case 1:
        System.out.println("User Registration");//Register
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter South African cell phone number: ");
        String phoneNumber = scanner.nextLine();
        boolean output = authService.register(username, password, phoneNumber);
                System.out.println(output);
                break;
       
        // This method is now private, only used internally
        
        case 2:
                // Login
                System.out.println("To login...");

                System.out.println("Please enter your username:");
                String enteredUsername = scanner.nextLine();

                System.out.println("Please enter password:");
                String enteredPassword = scanner.nextLine();

                System.out.println("Please enter CellPhone:");
                String enteredPhoneNumber = scanner.nextLine();
                
                
        boolean registered = authService.register(enteredUsername, enteredPassword, enteredPhoneNumber);

        if (registered ) {
            System.out.println("You have successfully logged in!");
                }else{
                    System.out.println("Login failed! Verify credentials.");
                }
                break;
        }
        scanner.close();
        }
}

    

