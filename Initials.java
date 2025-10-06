/*
Sabian York
cs2100
9/3/24
Initials
*/

import java.util.Scanner;

public class Initials
{
   public static void main(String []args)
   {
      Scanner input = new Scanner(System.in);
      
      System.out.print("First name: ");
      char firstInitial = input.next().toUpperCase().charAt(0);
      
      System.out.print("Middle name: ");
      char middleInitial = input.next().toUpperCase().charAt(0);
      
      System.out.print("Last name: ");
      char lastInitial = input.next().toUpperCase().charAt(0);
          
      System.out.println("Your initials are " + firstInitial + middleInitial + lastInitial);
   }
} 
     
     
     
    
     
     
     