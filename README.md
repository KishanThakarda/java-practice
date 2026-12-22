# Java Practice

A collection of Java programs I wrote while learning Java. I am learning step by step with the goal of becoming a Full Stack Java Developer.

## Projects

### 1. UserDetails (V1)
Takes the user's name, date of birth, age and address using `Scanner` and displays them.
- All code is written inside the `main()` method.
- Uses `nextLine()` for name, DOB and address, and `nextInt()` for age.
- An extra `nextLine()` is used after `nextInt()` to consume the leftover newline.

### 2. UserDetailsV2 (V2)
The same project, rewritten using object-oriented concepts.
- A constructor stores name, DOB, age and address.
- The `this` keyword separates instance variables from parameters.
- A `display()` method prints the details.
- `main()` only takes input and creates the object.

## Concepts Used

- Classes and objects
- Constructors and the `this` keyword
- Instance and local variables
- Methods
- User input with `Scanner`

## Sample Output

    Enter Your Name:
    Ram Kumar
    Enter Your dob:
    15/08/2003
    Enter your age:
    20
    Enter your address:
    Vadodara, Gujarat
    Your Name: Ram Kumar
    Your DOB: 15/08/2003
    Your Age: 20
    Your Address: Vadodara, Gujarat

## Project Structure

    ScannerClass/
      UserDetails.java
      UserDetailsV2.java

## What I Learned

- How `Scanner` skips input after `nextInt()` and how to fix it
- Why `this` is needed when a parameter and an instance variable have the same name
- How to create an object after taking input from the user

## Author

KISHAN THAKARDA
