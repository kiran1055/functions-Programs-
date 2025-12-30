public class FibonacciSeries 
{
    public static void main(String a[] ) 
   {
        int limit = 10;  // Example limit
        fibo(limit);
    }

    public static void fibo(int limit) 
    {
        int first = 0, second = 1;

        System.out.print("Fibonacci series up to " + limit + " terms: ");

        for (int i = 1; i <= limit; i++) 
	{
            System.out.print(first + " ");  // Print the current number

            int next = first + second;  // Calculate the next number in the series
            first = second;  // Move to the next number
            second = next;   // Move to the next number
        }
    }
}
