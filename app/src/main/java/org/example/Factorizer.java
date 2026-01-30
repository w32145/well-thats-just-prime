package org.example;

import java.util.ArrayList;

public class Factorizer {
  public Boolean isPrime(int num) {
    if (num < 2) {
      return false;
    }

    for (int i = 2; i < num; i++) {
      if (num % i == 0) {
        return false;
      }
    }
    return true;
  }

  public Boolean isComposite(int num) {
    if (num > 1 && !isPrime(num)) {return true;}
    else {return false;}
  }

  public ArrayList<Integer> primeFactors(Integer n) {
    // Implement your code here!
    ArrayList<Integer> list = new ArrayList<Integer>();
    for (int i = 2; i <= n; i++) {
      if (n % i == 0 && isPrime(i)) {
        list.add(i);
      }
    }
    return list;

  }
}
