package Deloitte;

public class StringCompress {

  public static String countIdenticalString(String input){


    StringBuilder result = new StringBuilder();

    char currentChar = input.charAt(0);

    int count = 1;

    for(int i=0; i<input.length(); i++){
      if(input.charAt(i) == currentChar){
        count++;

      }else {

        appendRun(result, currentChar, count);
        currentChar = input.charAt(i);
        count = 1;

      }
    }

    appendRun(result, currentChar, count);

    return result.toString();
  }

  public static void appendRun(StringBuilder result, char ch, int count){
    if(count > 2){
      result.append(ch).append(count);
    }else{
      for(int i=0; i<count; i++){
        result.append(ch);
      }
    }
  }
  

  public static void main(String[] args){
    String input = "aaabbcc";
    String result = countIdenticalString(input);
    System.out.println("Compressed string: " + result);
  }
}
