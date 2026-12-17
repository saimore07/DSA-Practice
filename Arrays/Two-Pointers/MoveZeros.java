/*
Leetcode: 283.Move Zeros

Difficulty:Easy

Approach:

Traverse the array from left  to right

maintain two pointers as curr and zeroPosition

if curr elenent is not zero the swap it with zeroPosition element and increment zeroPosition

Time Complexity:O(n)

 */

class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length,zeroPosition=0;

        for(int curr=0;curr<n;curr++){
            if(nums[curr]!=0){
                int temp=nums[curr];
                nums[curr]=nums[zeroPosition];
                nums[zeroPosition]=temp;

                zeroPosition++;
            }
            
        }
        
    }
}