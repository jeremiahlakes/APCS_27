import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords

        int a = 0; // Counter for valid passwords

        if (passwords.length == 0) {
            System.out.println("No passwords found.");
        } else {
            for (String password : passwords) {
                if (password.length() < 8) {
                    System.out.println(password + " is too short.");
                } else if (!password.matches(".*[A-Z].*")) {
                    System.out.println(password + " must contain at least one uppercase letter.");
                } else if (!password.matches(".*[a-z].*")) {
                    System.out.println(password + " must contain at least one lowercase letter.");
                } else if (!password.matches(".*\\d.*")) {
                    System.out.println(password + " must contain at least one digit.");
                } else if (!password.matches(".*[!@#$%^&*()].*")) {
                    System.out.println(password + " must contain at least one special character.");
                } else {
                    System.out.println(password + " is a valid password.");
                    a++;
                }
            }
        }
       System.out.println("The number of valid passwords is " + a);
		
	}
}
