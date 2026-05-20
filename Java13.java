//Q13. Write a java program to enter a number and print its reverse.
import java.util.*;
class Java13
{
public static void main(String args[])

{
Scanner sc= new Scanner(System.in);
int num;

int rev=0;

System.out.println("enter number");
num=sc.nextInt();
int temp = num;
while(num>0)
{
    rev=rev*10 + num% 10;
    num= num/10;

}
System.out.println("reverse of number is:" +rev);


}








}