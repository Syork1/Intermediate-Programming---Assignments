/* 
Sabian York
11/6/24
CS2100
Driver creates and sorts a list of course objects from a text file, 
displays the courses with the lowest and highest crns,
then prompts the user for a crn to search for. */
import java.util.Scanner;
import java.io.*;

public class Driver
{
   public static void main(String[] args)
   {
      final String FILE_NAME = "curr_enroll_spring.csv"; //file to read from
      Scanner keyboard = new Scanner(System.in); //create scanner for keyboard input     
      Course[] courseList = new Course[6000]; //list of all courses
      String[] currentCourse;
      int count = 0;
      int crnToSearch;
      
      try
      {
         Scanner infile = new Scanner(new File(FILE_NAME)); //connects to input file
         
         System.out.println("File successfully opened");
         
         infile.nextLine(); //use up first line, which doesn't contain course information
         
         while (infile.hasNext()) //iterate through infile and convert lines
         {                        //into courses, then add them to courseList
         
            currentCourse = infile.nextLine().split(",");
            
            courseList[count] = new Course(currentCourse[0], Integer.parseInt(currentCourse[1]), currentCourse[2],
                                          Integer.parseInt(currentCourse[3]), currentCourse[4], currentCourse[5].substring(1));
            count++;
         } 
         
         System.out.println("****************************************");
         System.out.printf("%d courses loaded into array\n", count);
         System.out.println("****************************************");
         
         selectionSort(courseList, count); //sort array by crn, low to high
         
         System.out.println("Array is sorted");
         System.out.printf("The course with the lowest crn is: \n%s \n", courseList[0]);
         System.out.printf("The course with the highest crn is: \n%s \n", courseList[count-1]);
         System.out.println("****************************************");
         System.out.println("Which crn would you like to find?"); 
         crnToSearch = keyboard.nextInt();
         if (binarySearch(courseList, 0, count, crnToSearch) > 0)
            System.out.println(courseList[(binarySearch(courseList, 0, count, crnToSearch))]);
         else
            System.out.printf("crn %d does not match any courses.", crnToSearch);
         
         infile.close();
      }
      catch(FileNotFoundException e) //throws exception if infile isn't found
      {
         throw new RuntimeException("File " + FILE_NAME + " not found.");
      }
   }
   
   
   /**
   The selectionSort method performs a selection sort on a partially 
   full course array. The array is sorted in ascending order by crn.
   @param array The array to sort.
   @param length The length of the full portion of the array.*/
   public static void selectionSort(Course[] array, int length)
   {
      int startScan, index, minIndex;
      Course minValue;

      for (startScan = 0; startScan < (length-1); startScan++)
      {
         minIndex = startScan;
         minValue = array[startScan];
         for(index = startScan + 1; index < length; index++)
         {
            //if (array[index].compareTo(minValue) < 1)
            if (array[index].getCrn() < minValue.getCrn())
            {
               minValue = array[index];
               minIndex = index;
            }
         }
         array[minIndex] = array[startScan];
         array[startScan] = minValue;
      }
   }
   

   /**
   The binarySearch method performs a binary search
   on a course array. 
   @param array The array to search.
   @param first The first element in the search range.
   @param last The last element in the search range.
   @param value The value to search for.
   @return The subscript of the value if found, otherwise -1.*/
   public static int binarySearch(Course[] array, int first,
                                  int last, int value)
   {
      int middle;     // Mid point of search
        
      // Test for the base case where the
      // value is not found.        
      // Calculate the middle position.
      middle = (first + last) / 2;
      
      if (first >= last)
         return -1;
          
      // Search for the value.
      if (array[middle].getCrn() == value)
         return middle;
      else if (array[middle].getCrn() < value)
         return binarySearch(array, middle + 1,
                             last, value);
      else
         return binarySearch(array, first,
                             middle - 1, value);
   }

}

      
