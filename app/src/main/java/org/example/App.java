package org.example;
import java.util.Scanner;
import java.util.ArrayList;

public class App {
  public static void main(String[] args) {
    // Test your Factorizer class using a driver program here!
    Factorizer factorizer = new Factorizer();
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter your number ");
    int num = scanner.nextInt();
    ArrayList<Integer> factors = factorizer.primeFactors(num);
    scanner.close();
    
    if (factorizer.isPrime(num)) {
      System.out.print(num + " is prime and its only factor is " + num);
    }
    else if (factorizer.isComposite(num)) {
      System.out.print(num + " is composite and its prime factors are " + factors);
    }
    else {
      System.out.print("number is 1 or less and has no prime factors");
    }
  }
}
