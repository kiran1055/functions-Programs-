public class Table 
{
    public static void table(int x) 
   {
        System.out.println("Multiplication Table of " + x + ":");
        for (int i = 1; i <= 10; i++) 
	{
            System.out.println(x + " x " + i + " = " + (x * i));
        }
    }
    public static void main(String[] args) 
    {
        int number = 10; 
        table(number);    
    }
}
