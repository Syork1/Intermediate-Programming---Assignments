/* 
Sabian York
9/27/24
CS2100
The Book class represents a book. It keeps track of 
the book's IBSN, title, publisher, and author.
*/
public class Book
{
   private String ibsn;
   private String title;
   private Author author;
   private String publisher;
   private int numPages;
   
   //Constructors
   
   /**
   Constructor
   @param ibsn the book's ibsn
   @param title the book's title
   @param author the author of the book
   @param publisher the book's publisher
   @param numPages the book's number of pages */
   public Book(String ibsn, String title, Author author, String publisher, int numPages)
   {
      this.ibsn = ibsn;
      this.title = title;
      this.author = author;
      this.publisher = publisher;
      this.numPages = numPages;
   }
   
   /** 
   Copy Constructor
   @param b book to copy */ 
   public Book(Book b)
   {
      this(b.ibsn, b.title, new Author(b.getAuthor()), b.publisher, b.numPages);
   }
   
   //Setters
   
   
   /**
   @param Ibsn the book's Ibsn */  
   public void setIbsn(String ibsn)
   {
      this.ibsn = ibsn;
   }
   
   /**
   @param title the book's title */  
   public void setTitle(String title)
   {
      this.title = title;
   }
   
   /**
   @param author the book's author */  
   public void setAuthor(Author auth)
   {
      author = new Author(auth);
   }
   
   /**
   @param publisher the book's publisher */  
   public void setPublisher(String publisher)
   {
      this.publisher = publisher;
   }
   
   /**
   @param numPages the book's page count */  
   public void setNumPages(int numPages)
   {
      this.numPages = numPages;
   }
   
   /**
   @return ibsn the book's IBSN */
   public String getIbsn()
   {
      return ibsn;
   }
   
   //getters
   
   
   /**
   @return title the book's title */
   public String getTitle()
   {
      return title;
   }
   
   /**
   @return author the book's author */
   public Author getAuthor()
   {
      return new Author(author);
   }
   
   /**
   @return publisher the book's publisher */
   public String getPublisher()
   {
      return publisher;
   }
   
   /**
   @return numPages the book's number of pages */
   public int getNumPages()
   {
      return numPages;
   }
   
   /** 
   toString returns a formatted string containing information about the book
   @return The book's title, author, ibsn, and number of pages*/
   @Override
   public String toString()
   {
      return String.format("%s, %s (IBSN-10 #%s, %d pages)", title, author, ibsn, numPages);
      
   }

   /**
   equals tests if two books have the same title, author, and IBSN.
   @param obj object to test
   @return boolean true if books are equal, false if not*/
   @Override
   public boolean equals(Object obj)
   {
      Book bObj = (Book)obj;
      return this.title.equals(bObj.title) &&
             this.author.equals(bObj.author) &&
             this.ibsn.equals(bObj.ibsn);  
   }
}   
 