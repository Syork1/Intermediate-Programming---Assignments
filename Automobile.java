/* 
Sabian York
11/1/24
CS2100
The automobile class represents an automobile. It extends the vehicle class. 
It stores the automobile's owner, make, model, year, mileage, the maximum number of passengers, and wether or not it is an SUV.
*/


public class Automobile extends Vehicle
{  
   private int numPassengers;
   private boolean isSUV;

   /**
   Constructor
   @param o the automobile's owner
   @param ma the automobile's make
   @param mo the automobile's model
   @param y the year the automobile was released
   @param mi the number of miles the automobile has driven
   @param p the maximum number of passengers
   @param suv wether or not the automobile is an suv*/    
   public Automobile(Person o, String ma, String mo, int y, int mi, int p, boolean suv)
   {
      super(o, ma, mo, y, mi);
      numPassengers = p;
      isSUV = suv;
   }
   
   
   //getters
   
   /**
   @return the maximum number of passengers*/
   public int getNumPassengers()
   {
      return numPassengers;
   }
   
   /**
   @return true if the automobile is a suv, false if not.*/  
   public boolean getIsSUV()
   {
      return isSUV;
   }
   
   
   //setters
   
   /**
   @param p the automobile's new maximum number of passengers*/
   public void setNumPassengers(int p)
   {
      numPassengers = p;
   }
   
   /**
   @param suv true if the automobile is a suv, false if not.*/
   public void setIsSUV(boolean suv)
   {
      isSUV = suv;
   }

   /**toString returns a formatted string containing information about the automobile
   @return the vehicle's owner, make, model, year,mileage, max number of passengers, and wether or not it is an SUV.*/      
   @Override
   public String toString()
   {
      if (isSUV)
         return String.format("%s %d passengers SUV", super.toString(), numPassengers);
      
      return String.format("%s %d passengers", super.toString(), numPassengers);
   }

   /**
   equals tests if two automobiles have the same information.
   @param obj object to test
   @return boolean true if automobiles are identical, false if not*/    
   @Override
   public boolean equals(Object obj)
   {
      Automobile other = (Automobile) obj;
      return super.equals((Vehicle) other) && this.numPassengers == other.numPassengers && this.isSUV == other.isSUV;
   }
}
   
   
   
   
   
   
   
   
   