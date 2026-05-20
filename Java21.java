//Q21.  Write a java program to check Number Is Prime Number or Not.
import java.util.*;
class Java21
{

public static void main(String args[])
{
Scanner sc= new Scanner(System.in);
int num;
int count=0;
System.out.println("enter number: ");
num=sc.nextInt();
for(int i=1;i<=num;i++)
{
if (num%i==0)
{
   count++;
}

}
if(count==2)
{
         System.out.println(num+"  is prime number");
}
else
{ 
            System.out.println(num+"  is not prime number");

}
}

}