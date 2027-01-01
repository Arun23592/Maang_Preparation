package Walmart;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingIndex {


  public static int nonRepeatIndex(String s){

    Map<Character, Integer> count = new HashMap<>();

    for(char ch: s.toCharArray()){
      count.put(ch, count.getOrDefault(ch, 0)+ 1);
    }

    for(int i=0; i<s.length(); i++){
      if(count.get(s.charAt(i)) == 1) return i;
    }

    return -1;
  }
  
  public static void main(String[] args){

    String s = "loveleetcode";
    int result = nonRepeatIndex(s);
    System.out.println(result);
  }
  
}


/**
 * 
 * Problem: First non-repeating character in a stream of orders
Given a string s of lowercase letters, return the index of the first character that appears exactly once. If none, return -1.
Examples:
- s = "leetcode" → 0 (l)
- s = "loveleetcode" → 2 (v)
- s = "aabb" → -1
Constraints: length up to 100,000. Aim for O(n) time.
Bonus if you finish early: explain how you’d handle a stream where characters arrive one by one and you must answer after each arrival.

 * 
 * 
 */