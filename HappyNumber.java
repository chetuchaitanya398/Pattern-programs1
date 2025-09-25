import java.util.Scanner;
public class HappyNumber
{
 public static void main(String [] args)
 {
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter a number");
  int num = sc.nextInt();
  int fastNum = num;
  int slowNum = num;
  do
  {
   fastNum = sumofsquare(sumofsquare(fastNum));
   slowNum = sumofsquare(sumofsuare(slowNum));
  }
   while(fastNum!=slowNum);
   if(slowNum==1)
   {
    System.out.println("Happy Number");
   }
   else
   {
    System.out.println("Not happy number");
   }
   static int sumofsquare(int num)
   {
    int sum$=0;
    while(num!=0)
    {
     int d=num%10;
     sum$+=d*d;
     num=num/10
    }
    return sum$;
   }
  }
 }   
    