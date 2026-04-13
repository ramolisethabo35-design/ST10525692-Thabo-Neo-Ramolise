package javaapplication8;

import java.util.Scanner;
import java.util.regex.Pattern;

public class SimpleRegistrationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // store user info
        String firstName = "";
        String lastName = "";
        String username = "";
        String password = "";
        String cellPhone = "";
        
        System.out.println("\n=============================================");
        System.out.println("   SIMPLE REGISTRATION SYSTEM");
        System.out.println("=============================================");
        System.out.println("This will help you create an account and login.");
        
        // get name
        System.out.println("\nStep 1 - User's name");
        System.out.print("First name: ");
        firstName = scanner.nextLine().trim();
        System.out.print("Last name: ");
        lastName = scanner.nextLine().trim();
        System.out.println("Hello " + firstName + " " + lastName + "!\n");
        
        // username
        System.out.println("Step 2 - Choose a username");
        System.out.println("Rule: must contain underscore _ and be 5 or less characters.");
        System.out.println("Correct: Thap_ a_b, mike_   Incorrect: Thab_ (no _), Thabo_neo (too long)");
        
        boolean validUsername = false;
        while (!validUsername) {
            System.out.print("Username: ");
            username = scanner.nextLine().trim();
            
            boolean hasUnderscore = username.contains("_");
            boolean shortEnough = username.length() <= 5;
            
            if (hasUnderscore && shortEnough) {
                System.out.println("Username OK.");
                validUsername = true;
            } else {
                if (!hasUnderscore) {
                    System.out.println("Missing underscore _");
                }
                if (!shortEnough) {
                    System.out.println("Too long (max 5 chars). Yours has " + username.length());
                }
            }
        }
        
        // password
        System.out.println("\nStep 3 - Choose a password");
        System.out.println("Must have:");
        System.out.println(" - at least 8 characters");
        System.out.println(" - one capital letter");
        System.out.println(" - one number");
        System.out.println(" - one special character like ! @ # $ %");
        System.out.println("Example: Vase1in$");
        
        boolean validPassword = false;
        while (!validPassword) {
            System.out.print("Password: ");
            password = scanner.nextLine();
            
            boolean longEnough = password.length() >= 8;
            boolean hasCapital = !password.equals(password.toLowerCase());
            boolean hasNumber = password.matches(".*\\d.*");
            boolean hasSpecial = !password.matches("[A-Za-z0-9]*");
            
            if (!longEnough) {
                System.out.println("To short, need 8+ chars");
            }
            if (!hasCapital) {
                System.out.println("Need a capital letter");
            }
            if (!hasNumber) {
                System.out.println("Need a number");
            }
            if (!hasSpecial) {
                System.out.println("Need a special character like ! @ #");
            }
            
            if (longEnough && hasCapital && hasNumber && hasSpecial) {
                System.out.println("Password looks correct.");
                validPassword = true;
            } else {
                System.out.println("Try again.");
            }
        }
        
        // cell phone
        System.out.println("\nStep 4 - South African cell phone number");
        System.out.println("Format: +27 then 9 digits (starting 6,7,8)");
        System.out.println("Example: +27721234567");
        
        boolean validPhone = false;
        while (!validPhone) {
            System.out.print("Cell number: ");
            cellPhone = scanner.nextLine().trim();
            
            // regex: +27 then 6/7/8 then 8 digits
            if (Pattern.matches("^\\+27[6-8][0-9]{8}$", cellPhone)) {
                System.out.println("Phone number saved.");
                validPhone = true;
            } else {
                System.out.println("Wrong use of numbers. Use +27721234567 style.");
            }
        }
        
        // registration complete
        System.out.println("\n=============================================");
        System.out.println("Registration is successful!");
        System.out.println("Username: " + username);
        System.out.println("Phone: " + cellPhone);
        
        // login
        System.out.println("\n=============================================");
        System.out.println("LOGIN");
        System.out.println("=============================================");
        
        boolean loggedIn = false;
        int attempts = 3;
        
        while (!loggedIn && attempts > 0) {
            System.out.println("Attempts left: " + attempts);
            System.out.print("Username: ");
            String loginUser = scanner.nextLine().trim();
            System.out.print("Password: ");
            String loginPass = scanner.nextLine();
            
            if (loginUser.equals(username) && loginPass.equals(password)) {
                loggedIn = true;
                System.out.println("\nLogin is successful!");
                System.out.println("Welcome MR/MRS " + firstName + " " + lastName + "!");
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("Wrong username or password. Try again.");
                } else {
                    System.out.println("Too many errors. Restart the program.");
                }
            }
        }
        
        if (loggedIn) {
            System.out.println("\nThank you for using us today.");
        }
        
        scanner.close();
    }
}
