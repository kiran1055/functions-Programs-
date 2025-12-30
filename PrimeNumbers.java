import java.util.Scanner;

public class PrimeNumbers 
{
    public static boolean isPrime(int num) 
    {
        if (num <= 1) 
	{
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) 
	{
            if (num % i == 0) 
	   {
                return false;  
            }
        }
        return true;  
    }
    public static void displayPrimeNumbers(int n) 
	{
        System.out.println("Prime numbers between 1 and " + n + " are:");
        for (int i = 1; i <= n; i++) 
	{
            if (isPrime(i))
	   {
                System.out.println(i);  
            }
        }
    }

    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();
        displayPrimeNumbers(n);
    }
}
