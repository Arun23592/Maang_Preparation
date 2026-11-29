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
