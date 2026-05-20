//Q11. Write a java program to calculate the sum of digits of a number
import java.util.*;
class Java11
{
public static void main(String args[])
{
Scanner sc= new Scanner(System.in);
int no;
int sum =0;
int rem;
System.out.println("enter number:");
no=sc.nextInt();
while(no!=0)
{
rem=no%10;
no=no/10;
sum=sum+rem;

}
System.out.println("sum of digits in a given number is:" + sum);



}



}