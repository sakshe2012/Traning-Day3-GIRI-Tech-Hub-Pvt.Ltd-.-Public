//Q14. Write a java program to check whether a number is palindrome or not.
import java.util.*;
class Java14
{
public static void main(String args[])
{

Scanner sc=new Scanner(System.in);
int num;
int rev=0;
System.out.println("enter number:");
num=sc.nextInt();
int temp=num;
while(num>0)
{
rev= rev*10 + num % 10;
num= num/10;
}
if(temp==rev)
{
System.out.println(temp +"is palindrome");
}
else
{

System.out.println(temp +"not is palindrome");
}
}







}