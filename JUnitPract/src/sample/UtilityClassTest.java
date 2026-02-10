package sample;

import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UtilityClassTest {

    @Test
    public void concatWords_inputStringsHelloWorld_OutputsOneString()
    {
        System.out.println("concatWords");
        String result = UtilityClass.concatWords("Hello", ", ", "world", "!");
        String expResult = "Hello, world!";
        assertEquals(expResult, result);
    }

    @Test
    public void computeFactorial_Factorial5_Is120()
    {
        System.out.println("ComputeFactorial 5");
        assertEquals("120",UtilityClass.computeFactorial(5));
    }

    @Test
    public void computeFactorial_Factorial5_Is120_2()
    {
        System.out.println("ComputeFactorial 6");
        assertEquals("720",UtilityClass.computeFactorial(6));
    }

    @Test
    public void computeFactorial_Factorial5_Is120_3()
    {
        System.out.println("ComputeFactorial 7");
        assertEquals("5040",UtilityClass.computeFactorial(7));
    }

    @Test(timeout=1000)
    public void computeFactorial_ComputesFactorialOfRandomNo_CalculatesFactorialOrTimesOut()
    {
        System.out.println("ComputeFactorial with time out");
        final int factorialOf = 1 + (int) (30000 * Math.random());
        System.out.println("computing " + factorialOf + '!'+ " =" );
        System.out.println(UtilityClass.computeFactorial(factorialOf));
    }

    @Test (expected=IllegalArgumentException.class)
    public void computeFactorial_FactorialNegative5_ThrowsException()
    {
        System.out.println("computeFactorial of 5");
        final int factorialOf = 5;
        System.out.println(factorialOf + "! = " + UtilityClass.computeFactorial(factorialOf));
    }
}