/*

Q22. Write a java program to Check Number Is Perfect Number or Not.
Example : perfect number, a positive integer that is equal to the sum of its factorial. The smallest perfect number is 6,which is the sum of 1, 2, and 3. Other perfect numbers are 28, 496, and 8,128.

*/

import java.util.*;
class Java22
{
public static void main(String args[])
{
 Scanner sc= new Scanner(System.in);
   int num;
  int sum=0;
  int i=1;
System.out.println("enter number");
num=sc.nextInt();
 while(i<num)
{
     if(num%i==0)  // factors 
{
       sum=sum+i;
}
i++;
}
 if(sum==num)
{
   System.out.println(num+" is perfect number");
}
else
{
     System.out.println(num+" is not perfect number");

}
}

}