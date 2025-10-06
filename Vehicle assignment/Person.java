/* 
Sabian York
10/23/24
CS2100
The person class represents a person. 
It stores the person's name, address, and phone number.
*/


public class Person
{
   private String name;
   private String address;
   private String phone;
   
   /**
   Constructor
   @param n the person's name
   @param a the person's address
   @param p the person's phone number*/
   public Person(String n, String a, String p)
   {
      name = n;
      address = a;
      phone = p;
   }
   
   //Getters
   
   /**
   @return The person's name*/
   public String getName()
   {
      return name;
   }

   /**
   @return The person's address*/   
   public String getAddress()
   {
      return address;
   }

   /**
   @return The person's phone number*/   
   public String getPhone()
   {
      return phone;
   }
   
   //Setters


   /**
   @param n the owner's new name*/   
   public void setName(String n)
   {
      name = n;
   }

   /**
   @param a the owner's new address*/     
   public void setAddress(String a)
   {
      address = a;
   }

   /**
   @param p the owner's new phone number*/     
   public void setPhone(String p)
   {
      phone = p;
   }

   /**toString returns a formatted string containing information about the person
   @return the person's name, address, and phone number*/   
   @Override
   public String toString()
   {
      return String.format("%s, %s, %s",name, address, phone);
   }

   /**
   equals tests if two people have the same information.
   @param obj object to test
   @return boolean true if people are identical, false if not*/     
   @Override
   public boolean equals(Object obj)
   {
      Person other = (Person) obj;
      return this.name.equals(other.name) && this.address.equals(other.address) && this.phone.equals(other.phone);
   }
}
   
   
   
   
   
   
   
   
   