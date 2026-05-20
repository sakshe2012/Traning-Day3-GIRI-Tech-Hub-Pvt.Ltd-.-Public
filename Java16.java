//Q16. Write a java program to find power of a number
import java.util.*;
class Java16
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int num;
int power;
int product=1;
int i=1;
System.out.println("enter number:");
num=sc.nextInt();
System.out.println("enter power:");
power=sc.nextInt();
while(i<=power)
{
product=product*num;
i++;
}
System.out.println("power is :" +product);
}
}