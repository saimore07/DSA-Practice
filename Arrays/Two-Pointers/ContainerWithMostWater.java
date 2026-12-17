/*

LeetCode:11.Container with most water

Time complexity:O(n)

Difficulty:Medium
 */



class Solution {
    public int maxArea(int[] height) {

        int left=0,right=height.length-1;
        int max=0;

        while(left<right){

            int width=right-left;
            int length=Math.min(height[left],height[right]);

            int curr=length*width;

            if(curr>max){
                max=curr;
            }
            
            if(height[left]>height[right]){
                right--;
            }
            else{
                left++;
            }

        }

        return max;
        
    }
}