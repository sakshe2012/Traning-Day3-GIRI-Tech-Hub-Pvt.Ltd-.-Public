//Q9. Write a java program to print a multiplication table of any number.
//Q9. Write a java program to print a multiplication table of any number.
import java.util.*;
class Java9
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int num;
int i=1;
System.out.println("enter number:");
num=sc.nextInt();
while(i<=10)
{
System.out.println(num+"*"+i+" ="+num*i);
i++;
}

}


}