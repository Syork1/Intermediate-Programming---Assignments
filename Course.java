/* 
Sabian York
11/5/24
CS2100
Course contains information about a college course such as subject, course number,
course title, crn, section, and instructor. */
public class Course implements Comparable<Course>
{
   private String subject;
   private int number;
   private String title;
   private int crn;
   private String section;
   private String instructor;
   
   /**
   Constructor
   @param subject course's subject
   @param number course's number
   @param title course's title
   @param crn course's crn
   @param section course's section
   @param instructor course's instructor*/
   public Course(String subject, int number, String title, int crn, String section, String instructor)
   {
      this.subject = subject;
      this.number = number;
      this.title = title;
      this.crn = crn;
      this.section = section;
      this.instructor = instructor;
   }
   
   /**
   @return the course's crn*/
   public int getCrn()
   {
      return crn;
   }
   
   /**
   toString returns a formatted string containing all information about the course*/
   @Override
   public String toString()
   {
      return String.format("%s %d %s %d %s %s", subject, number, title, crn, section, instructor);
   }
   
   /**
   equals tests if two courses have the same information
   @param obj object to be tested
   @return true if courses are equal, false if not*/
   @Override
   public boolean equals(Object obj)
   {
      Course other = (Course) obj;
      return this.toString().equals(other.toString());
   }
   
   /**
   compareTo compares the crns of two courses.
   @param other course to compare to
   @return 1 if this crn is greater than the other, 0 if they are equal, -1 if other is greater*/
   @Override
   public int compareTo(Course other)
   {
      if (this.crn > other.crn)
         return 1;
      else if (this.crn == other.crn)
         return 0;
      return -1;
   }
}