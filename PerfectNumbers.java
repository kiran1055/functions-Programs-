import java.util.Scanner;

public class PerfectNumbers
{
    public static boolean isPerfect(int num) 
    {
        int sum = 0;

        for (int i = 1; i <= num / 2; i++) 
	{
            if (num % i == 0) 
	    {
                sum += i;  
            }
        }
        return sum == num;
    }
    public static void displayPerfectNumbers(int n) 
    {
        System.out.println("Perfect numbers between 1 and " + n + " are:");
        for (int i = 1; i <= n; i++) 
	{
            if (isPerfect(i)) 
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
        displayPerfectNumbers(n);
    }
}
