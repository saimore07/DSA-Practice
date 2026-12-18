/*
Leetcode:42.Trapping Rain Water


Approach:

maintain two pointers as l=0, r=n-1
An integer variable water to store total water trapped
set lmax and rmax to zero
Move l and r towards center and find lmax and rmax for each bar


Time complexity:O(n)
 */
class Solution {
    public int trap(int[] height) {

        int n=height.length,l=0,r=n-1;
        int lmax=0,rmax=0;
        int water=0;

        while(l<r){

            lmax=Math.max(lmax,height[l]);
            rmax=Math.max(rmax,height[r]);

            if(lmax<rmax){
                water+=lmax-height[l];
                l++;
            }
            else{
                water+=rmax-height[r];
                r--;
            }
        }
        return water;
    }
}