/*
Q24. Write a java program to Check Number Is Strong Number or Not.
Example : 145==== 5!+4!+1!== 120+24+1===145
*/
import java.util.*;
class Java24
{
public static void main(String args[])
{
Scanner sc= new Scanner(System.in);
int n,r,i,f,temp;
int sum=0;
System.out.println("enter number:");
n=sc.nextInt();
temp=n;
while(n>0)
{

r=n%10;   // extracting digit
f=1;
i=1;
while(i<=r)
{
   f=f*i;         // factorial
   i++;
}
sum=sum+f;
n=n/10;

}
if(sum==temp)
{
System.out.println(temp+ " is strong nnumber");
}

else
{
  System.out.println(temp+ " is not strong nnumber");

}


}

}