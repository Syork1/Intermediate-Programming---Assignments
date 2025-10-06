/* 
Sabian York
11/1/24
CS2100
The vehicleDriver class creates a list of vehicle objects, then iterates through them to
find the oldest vehicles, and displays them as vehicles to be sold.
*/

import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;

public class VehicleDriver
{
   public static void main(String[] args) throws IOException
   {
      ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>(); //create array of vehicles
      ArrayList<String> vehicleTypes = new ArrayList<String>(); //creates an array list of the vehicle's types
      
      int oldestDate; //the year of the oldest vehicle in the array
      int sellCount = 1; //the number of vehicles to sell
            
      Scanner infile = new Scanner(new File("vehicles.txt")); //connect to input file
      
      while(infile.hasNext()) //adds all vehicles in vehicles.txt to an array
      {  
         String type = infile.nextLine(); //keeps track of what type of vehicle we're currently adding to the array
         
         vehicleTypes.add(type);
         
         if (type.equals("Truck")) //adds vehicle to array if it's a truck
            vehicles.add(new Truck(new Person(infile.nextLine(), infile.nextLine(), infile.nextLine()) , infile.nextLine(),
                                   infile.nextLine(), Integer.parseInt(infile.nextLine()), Integer.parseInt(infile.nextLine()),
                                   Integer.parseInt(infile.nextLine()), Integer.parseInt(infile.nextLine()) ));
         
         if (type.equals("Automobile")) //adds vehicle to array if it's an automobile
            vehicles.add(new Automobile(new Person(infile.nextLine(), infile.nextLine(), infile.nextLine()), infile.nextLine(),
                                        infile.nextLine(), Integer.parseInt(infile.nextLine()), Integer.parseInt(infile.nextLine()), 
                                        Integer.parseInt(infile.nextLine()), Boolean.parseBoolean(infile.nextLine()) ));
         
         if (type.equals("Taxi")) ////adds vehicle to array if it's a taxi
            vehicles.add(new Taxi(new Person(infile.nextLine(), infile.nextLine(), infile.nextLine()), infile.nextLine(),
                                  infile.nextLine(), Integer.parseInt(infile.nextLine()), Integer.parseInt(infile.nextLine()), 
                                  Integer.parseInt(infile.nextLine()), Boolean.parseBoolean(infile.nextLine()), new Person(
                                  infile.nextLine(), infile.nextLine(), infile.nextLine()) , infile.nextLine()));
      }
      
      oldestDate = vehicles.get(0).getYear(); //sets oldestDate equal to the date of the first vehicle in the array
            
      for(Vehicle i: vehicles) //iterates through array to find the date of the oldest vehicle(s)
      {
         if (i.getYear() < oldestDate)
            oldestDate =i.getYear();
      }
      
      System.out.println("Vehilces to be sold:\n");
      
      for(int i = 0; i<vehicles.size(); i++) //iterates through array to find all vehicles with the oldest date, and prints them to console
      {
         if (vehicles.get(i).getYear() == oldestDate)
         {
            System.out.printf("#%d: %s: %s \n\n", sellCount++, vehicleTypes.get(i), vehicles.get(i));
         }
      }

      infile.close();
   }
}
      
      