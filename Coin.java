/* 
Sabian York
9/19/24
CS2100
The coin class represents a coin with a chosen value, and wether it is heads up or face down
*/


import java.util.Random;

public class Coin
{
   private boolean heads; //true if coin landed heads, false if coin landed tails
   private int value; //the value of the coin
   Random rand = new Random(); //random used for tossing coin
   
   //constructor
   public Coin(int n)
   {
      value = n;
      toss();
   }
   
   /**
   toss randomizes the side a coin is currently on
   */
   public void toss()
   {
      if (rand.nextInt(2) == 1)
         heads = true;
      else
         heads = false;
   }
   
   /** 
   isHeads returns wether the coin is heads up.
   @return true if the coin is heads, and false if not.
   */
   public boolean isHeads()
   {
      return heads;
   }
   
   /**
   getValue returns the value of the coin.
   @return coin's value
   */
   public int getValue()
   {
      return value;
   }
      
}
   