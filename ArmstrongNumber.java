import java.util.Scanner;

public class ArmstrongNumber 
{
    public static int countDigits(int num) 
  {
        int count = 0;
        while (num > 0) 
	{
            count++;
            num /= 10;
        }
        return count;
    }
    public static boolean isArmstrong(int num) 
       {
        int originalNum = num;
        int sum = 0;
        int digits = countDigits(num);  
        while (num > 0) 
	{
            int digit = num % 10;
            sum += Math.pow(digit, digits);
            num /= 10;
        }
        return sum == originalNum;
    }
    public static void displayArmstrongNumbers(int n) 
    {
        System.out.println("Armstrong numbers between 1 and " + n + " are:");
        for (int i = 1; i <= n; i++) 
	{
            if (isArmstrong(i)) 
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
        displayArmstrongNumbers(n);
    }
}
