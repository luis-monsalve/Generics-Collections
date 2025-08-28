//*************************************************************
//
//
//  Program #:     Two
//
//  File Name:     Program2.java
//
//  Course:        ITSE 2317 Java Programming (Intermediate)
//
//
//  Description:   This program determines and prints the number of duplicate words in a sentence.
//
//******************************************************************
import java.util.*;
public class Program3
{
   //***************************************************************
   //
   //  Method:       main
   // 
   //  Description:  The main method of the program
   //
   //  Parameters:   String array
   //
   //  Returns:      N/A 
   //
   //**************************************************************
   public static void main(String[] args)
   {
       // Hashmap to store String keys and Integer values.
	   Map<String,Integer> myMap = new HashMap<>();

	    // Create an object of the main class and use it to call
	    // the non-static developerInfo and createMap methods
	    Program3 obj1 = new Program3();
	    obj1.developerInfo();
	    obj1.createMap(myMap);

	} // End of the main method
	
   //***************************************************************
   //
   //  Method:       developerInfo (Non Static)
   // 
   //  Description:  The developer information method of the program
   //
   //  Parameters:   None
   //
   //  Returns:      N/A 
   //
   //**************************************************************
   public void developerInfo()
   {
      System.out.println("Name:    Luis Alfredo Monsalve Ibarra");
      System.out.println("Course:  ITSE 2317 Java Programming (Intermediate)");
      System.out.println("Project: Three\n");
   } // End of the developerInfo method

    //***************************************************************
    //
    //  Method:       createMap (Non Static)
    //
    //  Description:  create map based on user input
    //
    //  Parameters:   yes
    //
    //  Returns:      N/A
    //
    //**************************************************************
   public void createMap(Map<String, Integer> myMap){

       Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String input = scanner.nextLine();

        while(!input.equalsIgnoreCase("no") ){

            //tokenize the input
            String[] tokens = input.split(" ");

            //process input text
            for(String token : tokens) {
                String word = token.toLowerCase();

                //if the map contains the word
                if (myMap.containsKey(word)) {
                    myMap.put(word, myMap.get(word) + 1);
                } else {
                    myMap.put(word, 1);
                }
            }
            printMap(myMap);

            myMap.clear();// clear entries in a map

            System.out.println("\nEnter a string or press \"no\" to quit:");
            input = scanner.nextLine();

		}

   }
    //***************************************************************
    //
    //  Method:       printMap (Non Static)
    //
    //  Description:  display map
    //
    //  Parameters:   yes
    //
    //  Returns:      N/A
    //
    //**************************************************************
   public void printMap(Map<String, Integer> myMap){
       Set<String> keys = myMap.keySet();

       //sort keys
       TreeSet<String> sortKey = new TreeSet<>(keys);

       System.out.printf("%nMap contains: %nKey\t\tValue%n");

       //generate output
       for(String key : sortKey){
           System.out.printf("%-10s%10s%n",key,myMap.get(key));
       }
   }
} // End of test class Program3
