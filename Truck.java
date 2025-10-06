/* 
Sabian York
10/23/24
CS2100
The truck class represents a truck, which is a sublcass of vehicle. 
Like the vehicle class, it stores the owner, make, model, year, and mileage.
Additionally, it stores the truck's maximum capacity (in tons) and the number of axles.
*/


public class Truck extends Vehicle
{
   private int capacity; //the truck's maximum capacity (in tons)
   private int numAxles; //the number of axles on the truck
   
   private final static int DEF_CAPACITY = 1; //default capacity
   private final static int DEF_AXLES = 2; //default axles
   
   /**
   Constructor
   @param o the truck's owner
   @param ma the truck's make
   @param mo the truck's model
   @param y the year the truck was released
   @param mi the number of miles the truck has driven
   @param cap the truck's maximum weight capacity
   @param ax the number of axles on the truck*/ 
   public Truck(Person o, String ma, String mo, int y, int mi, int cap, int ax)
   {
      super(o, ma, mo, y, mi);
      capacity = cap;
      numAxles = ax;
   }

   /**
   Constructor that takes creates a new owner object and sets capacity and number of axles to their defaults
   @param n the truck's owner's name
   @param a the truck's owner's address
   @param o the truck's owner's phone number
   @param ma the truck's make
   @param mo the truck's model
   @param y the year the truck was released
   @param mi the number of miles the truck has driven*/    
   public Truck(String n, String a, String p, String ma, String mo, int y, int mi)
   {
      this(new Person(n, a, p), ma, mo, y, mi, DEF_CAPACITY, DEF_AXLES);
   }
   
   //getters
       
   /**
   @return The truck's capacity (in tons)*/   
   public int getCapacity()
   {
      return capacity;
   }

   /**
   @return The number of axles on the truck*/   
   public int getNumAxles()
   {
      return numAxles;
   }
   
   
   //setters

   /**
   @param a the vehicle's new maximum capacity*/   
   public void setCapacity(int cap)
   {
      capacity = cap;
   }

   /**
   @param a the vehicle's new number of axles*/   
   public void setNumAxles(int ax)
   {
      numAxles = ax;
   }

   /**toString returns a formatted string containing information about the truck
   @return the truck's owner, make, model, year, mileage, capcity, and number of axles**/   
   @Override
   public String toString()
   {
      return String.format("%s %d tons %d axles", super.toString(), capacity, numAxles);
   }

   /**
   equals tests if two trucks have the same information.
   @param obj object to test
   @return boolean true if trucks are identical, false if not*/     
   @Override
   public boolean equals(Object obj)
   {
      Truck other = (Truck) obj;
      return this.toString().equals(other.toString());
   }
}