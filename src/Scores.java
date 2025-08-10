
/**
 *
 * @author Zachary Adolphsen
 * @version January 26, 2024
 * 
 * Scores class that holds methods to make changes or get information about a scores class
 */

import java.util.Random;

public class Scores {

    private int count;
    private int i;

    private int[] list;

    public Scores() { // default constructor
        count = 0;
        list = new int[2];
    }

    public Scores(int length) { //overloaded constructor
        count = 0;
        list = new int[length];
    }

    public int size() {
        return count;
    } //returns count of numbers in Scores class

    public boolean isEmpty() {
        if (count == 0)
            return true;
        else
            return false;
    }

    public void clear() {
        count = 0;
    }

    public int getFrequencyOf(int num) {
        int numCount = 0;
        for (i = 0; i < count; i++){ //steps through array and checks if there are multiple instances of the same number
            if (list[i] == num) 
                numCount++;
        }

        return numCount;
    }

    public boolean contains(int num) {
        for (i = 0; i < count; i++) {
            if (num == list[i])
                return true;
        }   
        
        return false;
    }

    public void add(int num) {
        if (count == list.length)
        {
            int tempLength = list.length * 2; //sets a new array with double the length of original
            int[] temp = new int[tempLength];
            for(i = 0; i < count; i++)
                temp[i] = list[i];  
            list = temp;
            temp = null;
        } 
        list[count]= num;
        count++;

    }
    
    public void remove(int num){
        for (i = 0; i < count - 1; i++){
            if (num == list[count])
                break;
            if (num == list[i]){
                list[i] = 0; // sets value of specific index to zero
                for (int j = i; j < count - 1; j++)
                    list[j] = list[j+1]; //moves the removed index to the end os the array
                count--;
                break;
            }
        }
    }
    
    public int remove(){
        if (count == 0){
            throw new IllegalStateException("The remove() method cannot be called on an empty list");
        }
        
        Random rand = new Random();
        int index = rand.nextInt(count);
        int answer = list[index];
        
        for (i = index; i < count - 1; i++) 
            list[i] = list[i+1]; // moves each number, after removed number, to the left
        count--;
        
        return answer;
    }

    public int get(int i){
        if (i < 0 || i >= count){
            throw new ArrayIndexOutOfBoundsException();
        }
        else
            return list[i];
    }
    
    
    public String toString(){
        String answer = getClass().getName() + "@count:" + count + ":list:[";
        for (i = 0; i < count; i++){
            if(i == count -1){
                answer += list[i] + "]"; // if last index is reached, ']' gets printed instead of a comma
                continue;
            }
            answer += list[i] + ", ";
        }
        return answer;
    }
            
    public boolean equals(Object o) {
        if (!(o instanceof Scores))
            return false;
        
        Scores s  = (Scores) o;
        
        if(this.count != s.count)
            return false;
        
        for(i = 0; i < count; i++){
            if (this.list[i] != s.list[i])
                return false;
        }
        
        return true;
    }

}
