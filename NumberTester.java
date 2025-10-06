/* 
Sabian York
9/17/24
CS2100
A program to display whether a set of numbers have repeating digits, 
whether they are even, and whether they are prime. */
import java.util.Scanner;
import java.io.*;


public class NumberTester
{
   public static void main(String [] args) throws IOException
   {
      Scanner infile = new Scanner(new File("numbers.txt"));//connect to input file
      PrintWriter outfile = new PrintWriter("numberSummary.txt");//connect to output file
      
      int num;//current number
      
      final char TRUE = '+';//char to be printed when a method returns true
      final char FALSE = '-';//char to be printed when a method returns false
      final String SPACING = "%-7c";//spacing for pluses and minuses
      
      
      outfile.println("        Repeat"); //Prints header
      outfile.printf("%s  %s  %s  %s \n", "Number", "Digits", "Even", "Prime");
             
      while (infile.hasNext()) 
      {
         num = infile.nextInt();//set num equal to current line of numbers.txt
         
         outfile.printf("%4s%6s", num, "");//prints current number
         
         if (isRepeatedDigits(num))//checks if num has repeated digits, then prints + if true or - if false
            outfile.printf(SPACING, TRUE);
         else
            outfile.printf(SPACING, FALSE);
            
         if (isEven(num))//checks if num is even, then prints + if true or - if false
            outfile.printf(SPACING, TRUE);
         else
            outfile.printf(SPACING, FALSE);
         
         if (isPrime(num))//checks if num has repeated digits, then prints + if true or - if false
            outfile.printf(SPACING, TRUE);
         else
            outfile.printf(SPACING, FALSE);
            
         outfile.println("");
          
         
      
      }
      
      infile.close();//closes input file
      outfile.close();//closes output file    
   
   
   
   }
   
   /**isPrime checks if a number is prime
   @param int n number to check
   @return boolean true if n is prime, false if not */
   public static boolean isPrime(int n)
   {
      for (int i=n-1 ; i > 2; i--)
         if (n % i == 0)
            return false;
      return true;
   }      
   
   
   /**isEven checks if a number is even
   @param int n number to check
   @return boolean true if n is divisible by 2, false if not */
   public static boolean isEven(int n)
   {
      if (n%2==0)
         return true;
      else
         return false;
   }
   
   /**isRepeatedDigits checks if a number has repeating adjacent digits
   @param int n number to check
   @return boolean true if n has repeating digits, false if not */
   public static boolean isRepeatedDigits(int n)
   {
      int old = 11;
      while (n!=0)
      {
         if (old == n % 10)
            return true;
         old = n % 10;
         n = n / 10;
      }
      return false;
           
   }

}