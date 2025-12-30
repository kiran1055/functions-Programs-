import java.util.*;
public class SearchDigit
{  
   public static boolean flag=false;
   public static void main(String x[])
   { 
      Scanner xyz  = new Scanner(System.in);
      System.out.println("Enter number");
	  int no=xyz.nextInt();
	  System.out.println("Enter search key");
	  int skey=xyz.nextInt();
	  boolean result=searchDigit(no,skey); //initial call 
	  if(result)
	  { System.out.println("Digit found");
	  }
	  else
	  { System.out.println("Digit not found");
	  }
   }
      public static boolean searchDigit(int no,int skey)
   {
         if(no!=0)
		 {   int rem = no %10;
			no = no/10;
			if(rem==skey)
			{ flag=true;
			}
			searchDigit(no,skey); //recursive call 
		 }
		 return flag;
   }
}
