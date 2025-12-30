import java.util.*;

public class PrimeCheckFun
{
    public static void main(String x[])
    {
        // Scanner object to accept user input
        Scanner sc = new Scanner(System.in);
        
        // Prompt user for a number
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        
        // Call the isPrime function and display the result
        if (isPrime(number)) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }
    }

    // Function to check if a number is prime
    public static boolean isPrime(int no) 
    {
        // Negative numbers, 0, and 1 are not prime
        if (no <= 1) 
	{
            return false;
        }
        
        // Check divisibility from 2 to the square root of the number
        for (int i = 2; i <= Math.sqrt(no); i++) 
	{
            if (no % i == 0) 
	   {
                return false; // Not prime if divisible by any number other than 1 and itself
            }
        }
        
        return true; // Prime number
    }
}
