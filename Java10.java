//Q10. Write a java program to count the number of digits in a number.
import java.util.*;
class Java10
{
public static void main(String args[])
{
Scanner sc= new Scanner(System.in);
int n;
int count=0;
System.out.println("enter number:");
n=sc.nextInt();
while(n>0)
{
count++;
n=n/10;

}
System.out.println("count of digits in a given number is:" + count);



}








}