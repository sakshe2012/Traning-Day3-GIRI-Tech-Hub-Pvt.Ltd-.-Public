//Q12. Write a java program to calculate the product of digits of a number
import java.util.*;
class Java12
{
public static void main(String args[])
{
Scanner sc= new Scanner(System.in);
int no;
int mul =1;
int rem;
System.out.println("enter number:");
no=sc.nextInt();
while(no!=0)
{
rem=no%10;
no=no/10;
mul=mul*rem;

}
System.out.println(" multiplication  of digits in a given number is:" + mul);



}








}