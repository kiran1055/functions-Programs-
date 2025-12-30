public class PalindromeCheck 
{
    public static void main(String[] x) 
   {
        int number = 121;  // Example number
        if (isPalim(number)) 
	{
            System.out.println(number + " is a palindrome.");
        } else {
            System.out.println(number + " is not a palindrome.");
        }
    }

    public static boolean isPalim(int no) 
      {
        int originalNumber = no;
        int reversed = 0;
        
        // Reverse the number
        while (no != 0) 
	{
            int digit = no % 10;  // Get the last digit
            reversed = reversed * 10 + digit;  // Append the digit to the reversed number
            no /= 10;  // Remove the last digit
        }
        
        // Check if the original number and the reversed number are the same
        return originalNumber == reversed;
    }
}
