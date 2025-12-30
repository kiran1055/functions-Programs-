import java.util.Scanner;

public class DuckNumbers 
{
    public static boolean isDuck(int num) 
    {
            if (num == 0) 
	{
            return false;
        }
        String strNum = Integer.toString(num);
        return strNum.indexOf('0') > 0; 
    }
    public static void displayDuckNumbers(int n) 
    {
        System.out.println("Duck numbers between 1 and " + n + " are:");
        for (int i = 1; i <= n; i++) 
	{
            if (isDuck(i)) 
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
        displayDuckNumbers(n);
    }
}
