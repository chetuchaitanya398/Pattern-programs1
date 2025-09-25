import java.util.Scanner;
class Fibanociseries
{
  public static void main(String args[])
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the series:");
    int n=sc.nextInt();
    int a=0;
    int b=1;
    int sum=a+b;
    System.out.println(a + " " + b + " ");
    for(int i=3; i<=n; i++)
    {
     System.out.println(sum + " ");
     a=b;
     b=sum;
     sum=a+b;
    }
    sc.close();
  }
}
    
