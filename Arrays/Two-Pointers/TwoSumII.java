/*
Leetcode:167. Two Sum II - Input Array Is Sorted
Difficulty:Medium

Approach:
The question says 1-indexed array,so add 1 while returning the result

Time Complexity:O(n)
 */

class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int left=0,right=numbers.length-1;
        
        while(left<right){

            int sum=numbers[left]+numbers[right];

            if(sum==target){
                return new int[]{left+1,right+1};
            }
            
            if(sum<target){
                left++;
            }
            else{
                right--;
            }

        }
        return new int[]{-1,-1};
    }
}