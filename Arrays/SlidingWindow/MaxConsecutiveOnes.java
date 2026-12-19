/*
Leetcode:485:Max Consecutive Oness

Time Complexity:O(n)
 */
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int n=nums.length;
        int cnt=0,max=0;

        for(int i=0;i<n;i++){

            if(nums[i]!=0){
                cnt++;
            }
            else{
                cnt=0;
            }
            
          max = Math.max(max, cnt); 
        }
        return max;
    }
}