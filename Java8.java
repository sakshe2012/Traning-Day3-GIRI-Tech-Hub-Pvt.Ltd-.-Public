//Q8. Write a java program to find the sum of all odd numbers between 1 to n.

import  java.util.*;
class Java8
{

public static void main(String args[])
{
Scanner sc= new Scanner(System.in);
int n;
int i=1;
int sum=0;
System.out.println("enter number :");
n= sc.nextInt();
while(i<=n)
{
if(!(i%2==0))
{
sum=sum+i;
}
i++;
}

System.out.println("sum of even nukbers is:" + sum);

}





}