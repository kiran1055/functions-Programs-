import java.util.Scanner;

public class StrongNumber 
{
    public static int factorial(int num) 
    	{
        int fact = 1;
        for (int i = 1; i <= num; i++) 
	{
            fact *= i;
        }
        return fact;
    }
    public static boolean isStrong(int num) 
    {
        int originalNum = num;
        int sum = 0;
        while (num > 0) 
	{
            int digit = num % 10;
            sum += factorial(digit);
            num /= 10;
        }
        return sum == originalNum;
    }

    public static void displayStrongNumbers(int n) 
	{
        System.out.println("Strong numbers between 1 and " + n + " are:");
        for (int i = 1; i <= n; i++) {
            if (isStrong(i)) 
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
        displayStrongNumbers(n);
    }
}
