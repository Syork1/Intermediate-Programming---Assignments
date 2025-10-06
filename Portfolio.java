import java.util.ArrayList;
/*
Sabian York
10/17/24
CS2100
Portfolio.java is a class meant to hold an array list of holding objects. */

public class Portfolio 
{
   private String owner; //The portfolio owner's name
   ArrayList<Holding> holdings; //The array list of holdings
   
   /**
   Constructor
   @param name the portfolio owner's name*/
   public Portfolio(String name)
   {
      owner = name;
      holdings = new ArrayList<Holding>();
   }
    
   /**
   @return name of the portfolio's owner*/
   public String getOwner()
   {
      return owner;
   }
   
   /**
   @return the number of holdings in the portfolio*/
   public int getNumHoldings()
   {
      return holdings.size();
   }
   
   /**
   @param h holding to be added to the portfolio*/
   public void addHolding(Holding h)
   {
      holdings.add(h);
   }
   
   /**
   getHolding finds and returns a specific holding
   @param symbol the symbol of the holding to get
   @return a copy ofthe requested holding*/
   public Holding getHolding(String symbol)
   {
      int i = 0;
      while(!symbol.equals(holdings.get(i).getStock().getSymbol())) //iterates through portfolio until intended holding is found
      {
         i++;
      }
      Holding hcopy = new Holding(holdings.get(i));
      return hcopy;
   }
   
   /**
   sellShares sells a given number of shares and returns the amount they sold for.
   @param num number of shares to sell
   @return amount the shares sold for*/
   public double sellShares(String symbol, int num)
   {
      int i = 0;
      while(!symbol.equals(holdings.get(i).getStock().getSymbol()))
      {
         i++;
      }
      
      double profit = holdings.get(i).sellShares(num);
      
      if (holdings.get(i).getNumShares() == 0)
      {
         holdings.remove(i);
      }
      
      return profit;
   }
   
   /*
   Copy constructor*/
   public ArrayList<Holding> getHoldings()
   {
      ArrayList<Holding> hcopy = new ArrayList<Holding>();
      for(int i = 0; i<holdings.size(); i++)
      {
         hcopy.add(holdings.get(i));
      }
      return hcopy;
   }
   
   /**
   toString returns the stock info, number of shares, purchase price, and current price of every holding in the portfolio.
   @return formatted string containing stock info, number of shares, purchase price, and current price of every holding in the portfolio*/
   @Override
   public String toString()
   {
      String s = "";
      for(int i = 0; i<holdings.size(); i++)
      {
         s += holdings.get(i);
      }
      return s;
   }
      
}
   