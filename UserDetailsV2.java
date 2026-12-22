/*English: Create a class UserDetailsV2 with name, dob, age and address. 
Use a constructor (with the this keyword) to initialize the values and a display() method to print them. 
Take the input from the user in main() and create the object*/

package ScannerClass;

import java.util.Scanner;

public class UserDetailsV2 {
	
	String name;
    String dob;
    int age;
    String address;
   
    
    UserDetailsV2(String name, String dob,int age, String address){
    	this.name = name;  // paramater or instance varible name same ho tab "this" use karna
    	this.dob = dob;
    	this.age = age;
    	this.address = address;
    	
    }
	
    public void Display() {
    	
    	System.out.println("Your Full Name: " + name);
    	System.out.println("Your DOB: " + dob);
    	System.out.println("Your Age: " + age);
    	System.out.println("Your Address: "+ address);
    }
	
	public static void main(String[] args) {
		
		
		
		Scanner sc = new Scanner(System.in);
		
		//name
		
		System.out.println("Enter Your Name:");
		String name = sc.nextLine();
		
		//dob
		
		System.out.println("Enter Your dob:");
		String dob = sc.nextLine();
		
		//age
		
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		
		sc.nextLine(); //just ignore \n 
		
		
		System.out.println("Enter your address;");
		String address = sc.nextLine();
		
		
		UserDetailsV2 obj1 = new UserDetailsV2(name, dob, age, address);
		obj1.Display();
		
		sc.close();
	}

}
