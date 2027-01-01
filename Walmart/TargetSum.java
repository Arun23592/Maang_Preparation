package Walmart;

public class TargetSum {


  public static int[] twoSum(int[] nums, int target){
    int left = 0;
    int right = nums.length - 1;

    
    while(left < right){
      int sum = nums[left] + nums[right];   //// recompute each iteration
      if(sum == target) return new int[]{left, right};

      if(sum < target) {
        left++;
      }

      if(sum > target){
        right--;
      }
    }

    return new int[]{-1, -1};
  }

  public static void main(String[] args){
    int[] nums = {2, 7, 11, 15};
    int target = 9;

    

    int[] twoSums = twoSum(nums, target);
    if(twoSums.length == 0){
      System.out.println("No solution found");
    }else{
      System.out.println("Indexes: "+ twoSums[0]+ ", "+ twoSums[1]);
    }
  }
  
}



/**
 * 
 * Problem: Given a sorted array nums and target, return the indices of the two numbers adding to target.
- [2,7,11,15], 9 → [0,1]
- [2,3,4], 6 → [0,2]
- [-1,0], -1 → [0,1]
- [1,2,3], 100 → [-1,-1]
- [3,3], 6 → [0,1]
Aim O(n) time, O(1) extra space. Paste your Java solution when done.

That passes all five examples, O(n) time, O(1) space. 
Lesson for tomorrow: any variable derived from loop pointers must be recomputed inside the loop.

 * 
 * 
 */