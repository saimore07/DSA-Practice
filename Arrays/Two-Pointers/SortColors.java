/*
Leetcode: 75.Sort Colors
Difficulty:Medium

Approach:

use Dutch national flag algorithm

Use 3 pointer low,mid,high

low=0,mid=0,high=n-1;

move all pointers to wards the center i.e increment low and mid ; deceremnt high based on conditions

if mid gets 0 swap it with low and increment both

if mid gets 1 just increment mid no need to swap

if mide gets 2 swap it with high and decrement high


Time Complexity:O(n)
 */

class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length;

        int low=0,mid=0,high=n-1;

        while(mid<=high){

            if(nums[mid]==0){
                int temp=nums[mid];
                nums[mid]=nums[low];
                nums[low]=temp;

                
                mid++;
                low++;

            }
            else if(nums[mid]==1){
                mid++;
            }
            else{
                int temp=nums[mid];
                nums[mid]=nums[high];
                nums[high]=temp;
    
                high--;

            }
        }

    }
}