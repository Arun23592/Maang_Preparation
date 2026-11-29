package Deloitte;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicateString {

  public static List<String> removeDuplicates(String[] str){

    Set<String> set = new LinkedHashSet<>();
    List<String> result = new ArrayList<>();

    for(String s: str){
      if(set.add(s)){
        result.add(s);
      }


    }

    return result;
  }
  
  public static void main(String[] args){
    String[] str = {"Phone", "Laptop", "Phone", "Tablet", "Laptop"};

    System.out.println(removeDuplicates(str));

  }
}
