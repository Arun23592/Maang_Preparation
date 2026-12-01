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



/***
 * Approach -- LinkedHashSet
 * 
 * I use a LinkedHashSet, which combines the O(1) lookup of a hash set with the insertion order of a linked list. 
 * Every string is added in order, and duplicates are ignored automatically. 
 * If I need to avoid the built-in, I'd use a HashSet for the seen-check and a list for the output, using seen.add()'s return value so each check is a single operation.
 *  This runs in O(n) time and O(n) space."
 * 
 * 
 */