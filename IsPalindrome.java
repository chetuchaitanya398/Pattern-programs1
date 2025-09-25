import java.util.Scanner;
class IsPalindrome
{ 
 public static boolean isPalindrome(int n)
 {
  int originalNum=n;
  int rev=0;
  while(n!=0)
  {
   int d=n%10;
   rev=(rev*10)+d;
   n=n/10;
  }
   if(rev==originalNum){
           return true;
   }else{
         return false;
   }
  }
  public static void main(String [] args)
  {
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter the number:");
   int input=sc.nextInt();
 
   System.out.println("number " + input +" isPalindrome: " + isPalindrome(input));
  }
 }