/* 
Sabian York
10/23/24
CS2100
The vehicle class represents a vehicle. 
It stores the vehicle's owner, make, model, year, and mileage.
*/


public class Vehicle
{
   private Person owner;
   private String make;
   private String model;
   private int year;
   private int mileage;

   /**
   Constructor
   @param o the vehicle's owner
   @param ma the vehicle's make
   @param mo the vehicle's model
   @param y the year the vehicle was released
   @param mi the number of miles the vehicle has driven*/   
   public Vehicle(Person o, String ma, String mo, int y, int mi)
   {
      owner = o;
      make = ma;
      model = mo;
      year = y;
      mileage = mi;
   }
   
   /**
   Constructor that sets the vehicle's mileage to zero
   @param o the vehicle's owner
   @param ma the vehicle's make
   @param mo the vehicle's model
   @param y the year the vehicle was released*/      
   public Vehicle(Person o, String ma, String mo, int y)
   {  
      this(o, ma, mo, y, 0);
   }
   
   
   //Getters

   /**
   @return The vehicle's owner*/   
   public Person getOwner()
   {
      return owner;
   }

   /**
   @return The vehicle's make*/     
   public String getMake()
   {
      return make;
   }

   /**
   @return The vehicle's model*/     
   public String getModel()
   {
      return model;
   }

   /**
   @return The vehicle's year*/     
   public int getYear()
   {
      return year;
   }

   /**
   @return The vehicle's mileage */     
   public int getMileage()
   {
      return mileage;
   }
   
   
   //Setters

   /**
   @param a the vehicle's new owner*/     
   public void setOwner(Person o)
   {
      owner = o;
   }
 
   /**
   @param a the vehicle's new make*/   
   public void setMake(String ma)
   {
      make = ma;
   }

   /**
   @param a the vehicle's new model*/    
   public void setModel(String mo)
   {
      model = mo;
   }

   /**
   @param a the vehicle's new year*/    
   public void setYear(int y)
   {
      year = y;
   }

   /**
   @param a the vehicle's new mileage*/    
   public void setMileage(int mi)
   {
      mileage = mi;
   }
   
   /**toString returns a formatted string containing information about the vehicle
   @return the vehicle's owner, make, model, year, and mileage*/   
   @Override
   public String toString()
   {
      return String.format("%s \n%s %s %d %d miles",owner, make, model, year, mileage);
   }

   /**
   equals tests if two vehicles have the same information.
   @param obj object to test
   @return boolean true if vehicles are identical, false if not*/     
   @Override
   public boolean equals(Object obj)
   {
      Vehicle other = (Vehicle) obj;
      return this.owner.equals(other.owner) && this.make.equals(other.make) && this.model.equals(other.model) && 
             this.year == other.year && this.mileage == other.mileage;   
   }
}