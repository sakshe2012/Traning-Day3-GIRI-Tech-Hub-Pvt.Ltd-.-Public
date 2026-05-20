//Q17. Write a java program to find all factors of a number.
import java.util.*;
class Java17
{
public static void main(String args[])
{
Scanner sc= new Scanner (System.in);
int num;
System.out.println("enter number:");
num=sc.nextInt();
int product=1;
for (int i=1;i<=num;i++)
{
    product=product*i;
}
System.out.println("factorial of given number is:" + product);
}

}