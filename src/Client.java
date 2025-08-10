/**
 *
 * @author Zachary Adolphsen
 * @version January 26, 2024
 * 
 * Client class to test out the methods created in the Scores class
 */

import java.util.Random;

public class Client {

    public static void main(String[] args) {
        Scores s = new Scores(16);
        
        Random rand = new Random();
        for (int i = 0; i < 32; i++){ //runs 32 times
            s.add(rand.nextInt(21)-10);
        }
        
        System.out.println(s.toString());
        
        s.add(6); // adds number 6 to the Scores object
        
        System.out.println("Size of the list after adding 6: " + s.size());
        
        System.out.println("Removing a random number: " + s.remove());
        
        System.out.println("Number at index 15: " + s.get(15));
        
        int num = s.get(15); // removes the number at index 15
        System.out.println("Frequency of " + num + " in array: " + s.getFrequencyOf(num));
        
        s.remove(num);// removes the number at the 15th index
        System.out.println("Frequency of " + num + " in array after first instance is removed: " + s.getFrequencyOf(num));
        
        System.out.println("Does the array contain the number 5?: " + s.contains(5));
        
        System.out.println(s.toString());
    }
    
}
