/*
   Leetcode:15. 3Sum
   Difficulty:Medium

   Approach:
   Sort the given arrays(nums) use Arrays.sort(nums)
   Kepp 1 pointer fixed using outer for loop and set the rest of the pointers according to the fixed pointer.
   Check for duplicate triplets and skip those.

   Time Complexity:O(n^2)

 */
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);
        int n=nums.length;
        List<List<Integer>>trip=new ArrayList<>();

        for(int i=0;i<n-2;i++){

            if(i>0 && nums[i]==nums[i-1]) continue;

            int l=i+1,r=n-1;

            while(l<r){
                int sum=nums[i]+nums[l]+nums[r];

            if(sum==0){
                trip.add(Arrays.asList(nums[i],nums[l],nums[r]));

                l++;
                r--;

                while(l<r && nums[l]==nums[l-1]) l++;
                while(l<r && nums[r]==nums[r+1]) r--;
            }
            else if(sum<0){
                l++;
            }
            else{
                r--;
            }
            }
        }
        
        return trip;
    }
}