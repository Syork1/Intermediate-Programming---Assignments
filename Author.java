/* 
Sabian York
9/27/24
CS2100
The Author class represents the author of a book. 
It stores the author's first name, last name, and email address.
*/

public class Author
{
   private String firstName;   
   private String lastName;
   private String emailAddress;
   
   //Constructors
   
   /**
   Constructor
   @param first the author's first name
   @param last the author's last name
   @param email the author's email address*/
   public Author(String first, String last, String email)
   {
      firstName = first;
      lastName = last;
      emailAddress = email;
   }
   
   /**
   Copy constructor
   @param auth The author object to make a copy of*/
   public Author(Author auth)
   {
      firstName = auth.getFirstName();
      lastName = auth.getLastName();
      emailAddress = auth.getEmailAddress();
   }
   
   //setters
   
   /**
   @param first the author's first name*/
   public void setFirstName(String first)
   {
      firstName = first;
   }

   /**
   @param last the author's last name*/   
   public void setLastName(String last)
   {
      lastName = last;
   }

   /**
   @param email the author's email address*/   
   public void setEmailAddress(String email)
   {
      emailAddress = email;
   }
   
   /**
   @return the author's first name*/
   public String getFirstName()
   {
      return firstName;
   }
   
   /**
   @return the author's last name*/
   public String getLastName()
   {
      return lastName;
   }   
   
   /**
   @return the author's email address*/
   public String getEmailAddress()
   {
      return emailAddress;
   }   
   
   /**toString returns a formatted string containing information about the author
   @return the author's first name, last name, and email address*/
   @Override
   public String toString()
   {
      return String.format("%s %s <%s>",firstName, lastName, emailAddress);
   }
   
   /**
   equals tests if two authors have the same name.
   @param obj object to test
   @return boolean true if authors are equal, false if not*/   
   @Override
   public boolean equals(Object obj)
   {
      Author aObj = (Author)obj;
      return firstName == aObj.getFirstName() && 
             lastName == aObj.getLastName();
   }
}   