/* 
Sabian York
10/17/24
CS2100
Stock.java is a class meant to hold information about a stock. */

public class Stock
{
   private String name; //stock's name
   private String symbol; //stock's symbol
   
   /**
   Constructor
   @param n the stock's name
   @param s the stock's symbol*/
   public Stock(String n, String s)
   {
      name = n;
      symbol = s;
   }
   
   /**
   @return the stock's name*/
   public String getName()
   {
      return name;
   }
   
   /**
   @return the stock's name*/   
   public String getSymbol()
   {  
      return symbol;
   }
   
   /**
   equals tests if two stocks have the same name and symbol.
   @param obj object to test
   @return boolean true if stocks are equal, false if not*/   
   @Override
   public boolean equals(Object obj)
   {
      Stock other = (Stock) obj;
      return this.name.equals(other.name) && this.symbol.equals(other.symbol);
   }

   /**toString returns a formatted string containing the stock's name and symbol
   @return the stock's name and symbol*/     
   @Override
   public String toString()
   {
      return String.format("%s: %s",symbol,name);
   }
}