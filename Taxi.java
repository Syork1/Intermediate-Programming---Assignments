/* 
Sabian York
11/1/24
CS2100
The taxi class represents an taxi. It extends the automobile class. 
It stores the taxi's owner, make, model, year, mileage, the maximum number of passengers, 
wether or not it is an SUV, the taxi's driver, and the driver's id.
*/


public class Taxi extends Automobile
{
   private Person driver;
   private String id;

   /**
   Constructor
   @param o the taxi's owner
   @param ma the taxi's make
   @param mo the taxi's model
   @param y the year the taxi was released
   @param mi the number of miles the taxi has driven
   @param p the maximum number of passengers
   @param suv wether or not the taxi is an suv
   @param dr the taxi's driver
   @param i the driver's id*/    
   public Taxi(Person o, String ma, String mo, int y, int mi, int p, boolean suv, Person dr, String i)
   {
      super(o, ma, mo, y, mi, p, suv);
      driver = dr;
      id = i;
   }
   
   //getters
   
   /**
   @return the taxi's driver*/
   public Person getDriver()
   {
      return driver;
   }
   
   /**
   @return the taxi driver's id*/
   public String getId()
   {
      return id;
   }
   
   
   //setters
   
   /**
   @param d the taxi's new driver*/
   public void setDriver(Person d)
   {
      driver = d;
   }
   
   /**
   @param i the taxi driver's new id*/
   public void setId(String i)
   {
      id = i;
   }
   
   /**
   toString returns a formatted string containing information about the taxi
   @return the taxi's owner, make, model, year,mileage, max number of passengers, 
   wether or not it is an SUV, the driver, and the driver's id.*/      
   @Override
   public String toString()
   {
      return String.format("%s, \nDriver: %s ID#%s", super.toString(), driver, id);
   }
   
   /**
   equals tests if two taxis have the same information.
   @param obj object to test
   @return boolean true if taxis are identical, false if not*/ 
   @Override
   public boolean equals(Object obj)
   {
      Taxi other = (Taxi) obj;
      return super.equals((Automobile) other) && this.driver.equals(other.driver) && this.id.equals(other.id);
   }
}
   
   
   
   
   
   
   
   