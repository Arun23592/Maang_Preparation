package Deloitte;

public class SecondLargestElement {

  public static void main(String[] args) {
  
  int[] num = {10, 25, 5, 40, 40, 30};

  int largest = Integer.MIN_VALUE;
  int second_Largest = Integer.MIN_VALUE;

  for(int n: num){
    if(n > largest){
      second_Largest = largest;
      largest = n;
    }else if(n > second_Largest && n != largest){
      second_Largest = n;
    }
    
  }
  System.out.println("Second Largest Element: "+ second_Largest);
}
}

/**
 * 
 * I track the largest and second-largest values in a single pass. 
 * When a new value is bigger than the current max, the old max becomes the second. 
 * When it's smaller but bigger than the current second, it replaces the second. 
 * Equal values are ignored, so duplicates don't break the result. 
 * This runs in O(n) time and O(1) space, without sorting."
 * 
 */