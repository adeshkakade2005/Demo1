import java.util.*;
public class Prime
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("ENter a number:");
        int a=sc.nextInt();

        int count=0;
        if(a<=1)
        {
            System.out.println("NUmber is not prime."); 
        }
        else
        {
            for(int div=2;div<=Math.sqrt(a);div++)
            {
                    if(a%div==0)
                    {
                        count++;
                        break;
                    }
            }
        
        
            if(count==0)
            {
                System.out.println(a+ " is prime");
            }
            else
            {
                System.out.println(a+ " is not prime");
            }
        }
    }
}
