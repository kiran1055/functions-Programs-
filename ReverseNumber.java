public class ReverseNumber 
{
    public static void main(String [] x) 
    {
        int number = 12345;  // Example number
        int reversedNumber = getRev(number);
        System.out.println("The reverse of " + number + " is " + reversedNumber);
    }

    public static int getRev(int no) 
    {
        int reversed = 0;
        
        while (no != 0) 
	{
            int digit = no % 10;  // Get the last digit
            reversed = reversed * 10 + digit;  // Append the digit to the reversed number
            no /= 10;  // Remove the last digit from the number
        }
        
        return reversed;
    }
}
