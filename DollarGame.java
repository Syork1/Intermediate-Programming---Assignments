/* 
Sabian York
9/19/24
CS2100
DollarGame plays a game where players flip coins, then add their
value to that player's score for each coin that lands on heads. 
The goal is to get a score of exactly 100 without going over.
*/

public class DollarGame
{
   public static void main(String [] args)
   {
      //initialize a quarter, nickel, and dime for each player
      Coin p1Quarter = new Coin(25);
      Coin p1Dime = new Coin(10);
      Coin p1Nickel = new Coin(5);
      Coin p2Quarter = new Coin(25);
      Coin p2Dime = new Coin(10);
      Coin p2Nickel = new Coin(5);
      
      int p1Score = 0; //player 1 score
      int p2Score = 0; //player 2 score
      int roundCount = 1; //tracks the current round of the game
      
      while ((p1Score != 100) && (p2Score != 100))
      {
         //adds processed coins to player 1's score
         p1Score += processOneCoin(p1Quarter)
                  + processOneCoin(p1Dime)
                  + processOneCoin(p1Nickel);
                  
         //adds processed coins to player 2's score
         p2Score += processOneCoin(p2Quarter)
                  + processOneCoin(p2Dime)
                  + processOneCoin(p2Nickel);
                  
         //prints both player's score         
         System.out.printf("Round %2d: Player 1: %3d, Player 2: %3d \n", roundCount, p1Score, p2Score);
         
         //increases current round count
         roundCount += 1;
                  
         //resets player 1's score to zero if it is over 100
         if (p1Score > 100) 
         {
            System.out.println("Resetting player 1 to 0");
            p1Score = 0;
         }
         
         //resets player 2's score to zero if it is over 100
         if (p2Score > 100)
         {
            System.out.println("Resetting player 1 to 0");
            p2Score = 0;        
         }
         
      }
      
      //displays the winner
      
      if ((p1Score == 100) && (p2Score ==100))
         System.out.println("It's a tie!");
      else if (p1Score == 100)
         System.out.println("Player 1 wins!");
      else
         System.out.println("Player 2 wins!");   
   }
   
   
   
   /**
   processOneCoin tosses the Coin and returns the Coin value
   *if* it is heads up. Otherwise, 0 is returned
   @param c the Coin object to be tossed
   @return the value of the coin if heads is up, 0 otherwise
   */
   public static int processOneCoin(Coin c)
   {
      c.toss();
      if (c.isHeads())
         return c.getValue();
      return 0;
   }
}