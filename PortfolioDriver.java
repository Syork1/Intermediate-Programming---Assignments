import java.util.Scanner;
import java.io.*;
import java.time.LocalDate;
/*
Sabian York
10/17/24
CS2100
PortfolioDriver is a class to allow a user to sell shares of a stock, 
then create an output file of information about their portfolio. */
public class PortfolioDriver
{
   public static void main(String[] args) throws IOException
   {
      double profit = 0.0; //profit from selling shares
      double highestVal = 0; //Portfolio's highest holding value
      double totalVal = 0; //Portfolio's total value
      String highestValSymbol = ""; //name of the holding with the highest value
      int numShares; //number of shares to be sold
      
      
      Scanner infile = new Scanner(new File("holdings.txt")); //connect to input file
      PrintWriter outfile = new PrintWriter("PortfolioSummary.txt");//connect to output file
      Scanner keyboard = new Scanner(System.in); //create scanner for keyboard input
      
      //Create and fill portfolio from holdings.txt
      Portfolio portfolio = new Portfolio(infile.nextLine());
      while(infile.hasNext())
      {
         portfolio.addHolding(new Holding(new Stock(infile.nextLine(),infile.nextLine()),infile.nextInt(),infile.nextDouble(),infile.nextDouble()));
         if(infile.hasNext())
            infile.nextLine();
      }
      
      //Prompt user for which stock to sell, then checks that the stock exists. 
      //Loops until valid stock name is input.
      System.out.println("Which stock would you like to sell shares of?");
      String shareToSell = keyboard.nextLine();
      boolean shareExists = false;
      while (shareExists = false)
      {
         for(int i = 0; i<portfolio.getNumHoldings(); i++)
         {
            if (portfolio.getHoldings().get(i).getStock().getSymbol().equals(shareToSell))
               shareExists = true;
         }
            
         if (!shareExists)
         {
             System.out.println("That share doesn't exist. Please try again.");
         }
      }
      
      numShares = portfolio.getHolding(shareToSell).getNumShares();
      System.out.println("Current Shares: " + numShares); //prints number of currently owned shares
      
      
      System.out.println("How many stocks would you like to sell?"); //prompts user for number of shares to sell
      int numToSell = keyboard.nextInt();    
      do
      {
         if (numToSell < 0)
         {
            System.out.println("Sale failed. Please enter a positive number."); //reprompts user if negative number is entered
            numToSell = keyboard.nextInt();
         }
            
         if (numToSell > numShares)
         {
            System.out.printf("You do not have %d shares. Please enter a number equal to or less than %d.\n",
                              numToSell, numShares); //reprompts user if number larger than the number 
            numToSell = keyboard.nextInt();          //of owned shares is entered
         }
                              
         if (numToSell > 0 && numToSell <= numShares)
         {
                  profit = portfolio.sellShares(shareToSell, numToSell);//sells shares if number entered is valid
         }
      }
      while(numToSell < 0 || numToSell > numShares); //checks that the number entered is valid, repeats if not
      
      System.out.printf("%d shares sold for $%,.2f \n\n", numToSell, profit); 
      
      
      //Calculates the highest value of a single holding, 
      //as well as the total value of all holdings in the portfolio.
      for(int i = 0; i <portfolio.getNumHoldings(); i++)
      {
         double holdingVal = portfolio.getHoldings().get(i).getNumShares() * 
            portfolio.getHoldings().get(i).getCurrentPrice();
         if (highestVal < holdingVal)
            {
               highestValSymbol = portfolio.getHoldings().get(i).getStock().getSymbol();
               highestVal = holdingVal;
            }
         totalVal += holdingVal;    
      }
      
      //Prints portfolio header to console
      System.out.println("Your updated portfolio:");
      System.out.printf("%s's Portfolio \n\n",portfolio.getOwner());
      
      //iterate through holdings and prints every holding to console
      for(int i = 0; i<portfolio.getNumHoldings(); i++)
      {
         System.out.println(portfolio.getHoldings().get(i));
         System.out.println("\n");
      }

      //Prints portfolio header to PortfolioSummary
      outfile.printf("%s's Portfolio as of %s \n\n",portfolio.getOwner(),LocalDate.now());
            
      //Prints highest single holding value and total portfolio value to PortfolioSummary               
      outfile.printf("Highest value holding is %s with a value of $%,.2f \n", highestValSymbol, highestVal);
      outfile.printf("Total value of portfolio is $%,.2f \n\n\n", totalVal);      
      
      outfile.println("Current holdings: \n");
      //iterate through holdings and prints every holding to PortfolioSummary
      for(int i = 0; i<portfolio.getNumHoldings(); i++)
      {
         outfile.println(portfolio.getHoldings().get(i));
         outfile.println("\n");
      }
      
      System.out.println("Your portfolio summary has been written to PortfolioSummary.txt.");
      
      
      
      infile.close();//close input file
      outfile.close();//close output file  
   }
}
       
      
