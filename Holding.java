/* 
Sabian York
10/17/24
CS2100
Holding.java is a class meant to hold information about a holding of a specific stock. */

public class Holding 
{
   private Stock stock; //contains the name and symbol of the stock
   private int numShares; //number of shares owned
   private double purchasePrice; //price the holding was originally purchased for
   private double currentPrice; //current price of the holding
   
   //Constructors
   /**
   Constructor
   @param st the stock
   @param num the number of shares owned
   @param pp the holding's purchase price
   @param cp the holding's current price*/
   public Holding(Stock st, int num, double pp, double cp)
   {
      stock = st;
      numShares = num;
      purchasePrice = pp;
      currentPrice = cp;
   }
   
   /**
   Copy constructor
   @param h the other holding to copy*/
   public Holding(Holding h)
   {
      this(h.getStock(), h.getNumShares(), h.getPurchasePrice(), h.getCurrentPrice());
   }
   
   /**
   @return stock's name and symbol*/
   public Stock getStock()
   {
      return stock;
   }
   
   /**
   @return number of shares owned*/
   public int getNumShares()
   {
      return numShares;
   }
   
   /**
   @return holding's purchase price*/
   public double getPurchasePrice()
   {
      return purchasePrice;
   }

   /**
   @return holding's current price*/   
   public double getCurrentPrice()
   {
      return currentPrice;
   }
   
   /**
   sellShares sells a given number of shares and returns the amount they sold for.
   @param num number of shares to sell
   @return amount the shares sold for*/
   public double sellShares(int num)
   {
      numShares -= num;
      return num * currentPrice;
   }

   /**
   @param price new current price*/
   public void setCurrentPrice(double price)
   {
      currentPrice = price;
   }

   /**
   equals tests if two holdings have the same stock, numshares, purchase price, and current price.
   @param obj object to test
   @return boolean true if stocks are equal, false if not*/    
   @Override
   public boolean equals(Object obj)
   {
      Holding other = (Holding) obj;
      return (this.stock.equals(other.stock) && this.numShares == other.numShares &&
              this.purchasePrice == other.purchasePrice && this.currentPrice == other.currentPrice);
   }
   
   /**
   toString returns a holding's stock info, number of shares, purchase price, and current price as a formatted string.
   @return formatted string of stock info, number of shares, purchase price, and current price*/
   @Override
   public String toString()
   {
      return String.format("%s \n%d shares \nPurchase price: $%,.2f \nCurrent  price: $%,.2f",stock, numShares, purchasePrice, currentPrice);
   }
}
   