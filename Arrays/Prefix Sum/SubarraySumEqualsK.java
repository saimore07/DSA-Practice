/*
Leetcode: 560.Subarray Sum Equals k.
Difficulty:medium
 */

class Solution {
    public int subarraySum(int[] nums, int k) {

        int res=0,curr=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);

        for(int i:nums){
            curr+=i;
            res+=map.getOrDefault(curr-k,0);
            map.put(curr,map.getOrDefault(curr,0)+1);
        }
        return res;
    }
}