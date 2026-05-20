//Q6. Write a java program to find the sum of all natural numbers between 1 to n.

import java.util.*;
class Java6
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
sum=sum+i;
i++;
}
System.out.println("sum is:" + sum);

}




}