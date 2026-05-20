//Q20. Write a java program to swap first and last digits of a number.
import java.util.*;
class Java20
{
public static void main(String args[])
{

Scanner sc= new Scanner(System.in);

int n,x,i,num,first,last,mid,count,temp;
System.out.println("enter number");
n=sc.nextInt();
temp=n;
count=0;
while(n>0)
{
count++;
n=n/10;

}
System.out.println("no of digit: " + count);
n=temp;
x=1;
i=1;
while(i<count)
{
 x=x*10;
i++;
}
System.out.println("X factor is: " +x );
first=n/x;
mid=(n%x)/10;
last=n%10;
System.out.println("first digit: "+first);
System.out.println("middle digits: "+mid);
System.out.println("last digit: "+last);

num=last*x + mid*10 +first;
System.out.println("first and last digit swapped number is: "+num);


}


}