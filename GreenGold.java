/*
Sabian York
CS2100
9/7/24
This program plays an altered version of the game Fizz Buzz
*/

import java.util.Scanner;

public class GreenGold
{
   public static void main(String[] args)
   {
      //initializing variables
      int start,
          end;
      
      //Create scanner
      Scanner Keyboard = new Scanner(System.in);
      
      System.out.println("Welcome to UVM's edition of FizzBuzz, called GreenGold");
      
      //ask user for starting and ending values, repeat if the 
      //value of end isn't larger than the value of start
      //or if the value of start isn't positive
      do
         {
         System.out.print("Enter the starting value: ");
         start = Keyboard.nextInt();
         System.out.print("Enter the ending value: ");
         end = Keyboard.nextInt();
         if (start <= 0 || start >= end)
            System.out.println("A low of " + start + " and a high of " + end + " is not a valid choice");
         }
      while (start <= 0 || start >= end);
      
      //arithmetic calculations, printing results
      for (int current = start; current <= end; current++)
         {
         if ((current % 2 == 0) && (current % 5 == 0))
            System.out.println("CATAMOUNT");
         else if (current % 2 == 0)
            System.out.println("GOLD");
         else if (current % 5 == 0)
            System.out.println("Green");
         else
            System.out.println(current);
         }   
      }
   }