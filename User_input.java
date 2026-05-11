import java.util.Scanner;
public class User_input {
   public static void main(String[] args){

   System.out.println("Taking Input from User");
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter number 1");
   // int a = sc.nextInt();
   // System.out.println("Enter the number 2");
   // int b = sc.nextInt();
   // int sum = a+b;
   // System.out.println("The sum of these number is ");
   // System.out.println(sum);
   
      boolean b1 = sc.hasNextInt();       //checks is the input is integer value or not.   
      System.out.println(b1);
      
      sc.nextLine();
      System.out.println("Enter the your Sentences to print by compiler on terminal again:");
      Scanner a = new Scanner(System.in);
      String str = sc.nextLine();
      System.out.println(str);
   }
}
