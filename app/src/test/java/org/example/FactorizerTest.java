package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

class FactorizerTest {
  Factorizer factorizer = new Factorizer();
  @Test
  void itReturnsAnEmptyListForZero() {
    assertEquals(factorizer.primeFactors(0), new ArrayList<Integer>());
  }

  @Test
  void FactorTest1() {
    ArrayList<Integer> expected = new ArrayList<Integer>();
    expected.add(2);
    expected.add(5);
    assertEquals(factorizer.primeFactors(100), expected);
  }

  @Test
   void FactorTest2() {
    ArrayList<Integer> expected = new ArrayList<Integer>();
    expected.add(5);
    expected.add(7);
    assertEquals(factorizer.primeFactors(35), expected);
   }


  @Test
   void FactorTest3() {
    ArrayList<Integer> expected = new ArrayList<Integer>();
    expected.add(2);
    expected.add(3);
    assertEquals(factorizer.primeFactors(24), expected);
   }

   @Test
   void FactorTest4() {
    ArrayList<Integer> expected = new ArrayList<Integer>();
    expected.add(17);
    assertEquals(factorizer.primeFactors(17), expected);
   }

      @Test
   void FactorTest5() {
    ArrayList<Integer> expected = new ArrayList<Integer>();
    expected.add(2);
    assertEquals(factorizer.primeFactors(2), expected);
   }
}
