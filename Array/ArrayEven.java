import java.util.*;
public class ArrayEven
{
  public static void main(String args[])
  {
   int a[]=new int[5];
   int i;
   System.out.println("Enter elements");
   Scanner sc=new Scanner(System.in);
   for(i=0;i<a.length;i++)
   {
   a[i]=sc.nextInt();
   }
   System.out.println("Even elements in array");
   for(i=0;i<a.length;i++)
   {
      if(a[i]%2==0)
	  {
	    System.out.println(a[i]);
		}
   }
   		   System.out.println("Odd elemntsin array");
      for(i=0;i<a.length;i++)
	  {
		  if(a[i]%2!=0)
		{

		   System.out.println(a[i]);
		   
		   }
	  
   }
   }
}
		   
