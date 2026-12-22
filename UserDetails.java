/*Write a Java program that takes the user's full name, date of birth, age and address using Scanner, and displays them.*/


package ScannerClass;
import java.util.Scanner;

public class UserDetails {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		//Full name
		System.out.println("Enter Your Name:");
		String name = sc.nextLine();
		
		
		//DOB
		
		System.out.println("Enter your DOB");
		String dob = sc.nextLine();
		
		
		//age
		
		System.out.println("Enter your Age");
		int age = sc.nextInt();
		
		sc.nextLine(); // just ignore \n 
		
		//address
		
		System.out.println("Enter your address");
		String address = sc.nextLine();
		
		
		System.out.println("Your Full Name:"+ name);
		System.out.println("Your Full Name:"+ dob);
		System.out.println("Your Full Name:"+ age);
		System.out.println("Your Full Name:"+ address);
		
		
		
		
		sc.close();
	}
	

}
