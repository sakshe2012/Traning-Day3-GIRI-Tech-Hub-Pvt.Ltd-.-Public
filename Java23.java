/*
Q23. Write a java program to Check Number Is Duck Number or Not.
Example : A Duck number is a positive number which has zeroes present in it, For example 3210, 8050896, 70709 are all Duck numbers.
*/

import java.util.*;
class Java23
{
public static void main(String args[])
{
Scanner sc= new Scanner(System.in);
int num;
Boolean flag=false;
System.out.println("enter number");
num=sc.nextInt();
while(num>0)
{
int rem=num%10;  // reaminder 
if(rem==0)          // reminder is zero or not
{
       flag=true;
        break;
}
num=num/10;      // quoteiont

}

if(flag)
{
   System.out.println(" is Duck number");

}

else
{
   System.out.println(" is not duck numbr");

}


}


}