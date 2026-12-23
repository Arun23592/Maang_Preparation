package Deloitte;

public class StringCompress {

  public static String countIdenticalString(String input){


    StringBuilder result = new StringBuilder();

    char currentChar = input.charAt(0);

    int count = 1;

    for(int i=0; i<input.length(); i++){
      if(input.charAt(i) == currentChar){
        count++;

      }
    }

    return result.toString();
  }
  

  public static void main(String[] args){
    String input = "aaabbcc";
    String result = countIdenticalString(input);
    System.out.println("Compressed string: " + result);
  }
}
