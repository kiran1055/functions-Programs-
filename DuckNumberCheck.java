public class DuckNumberCheck 
{
    public static void main(String x[]) 
    {
        int number = 3210;  // Example number
        if (isDuck(number)) 
	{
            System.out.println(number + " is a Duck number.");
        } else {
            System.out.println(number + " is not a Duck number.");
        }
    }

    public static boolean isDuck(int no) 
    {
        // Convert the number to a string for easier checking
        String numberStr = Integer.toString(no);

        // A number that starts with '0' cannot be a Duck number
        if (numberStr.charAt(0) == '0') 
	{
            return false;
        }

        // Check if the number contains any '0' (excluding the first character)
        for (int i = 1; i < numberStr.length(); i++) 
	{
            if (numberStr.charAt(i) == '0') 
	   {
                return true;
            }
        }

        // If no '0' found, it's not a Duck number
        return false;
    }
}
