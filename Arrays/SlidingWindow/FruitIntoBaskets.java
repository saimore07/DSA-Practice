/*
Leetcode: 904.Fruit into Baskets.
Difficulty:Medium
 */

class Solution {
    public int totalFruit(int[] fruits) {

        int n=fruits.length;
        int l=0,r=0,maxlen=0,len=0;

        HashMap<Integer,Integer>h=new HashMap<>();

        while(r<n){

            h.put(fruits[r],h.getOrDefault(fruits[r],0)+1);
            r++;

            while(h.size()>2){

                h.put(fruits[l],h.get(fruits[l])-1);

                if(h.get(fruits[l])==0){
                    h.remove(fruits[l]);
                }

                l++;
            }

            len=r-l;
            maxlen=Math.max(len,maxlen);
        }

        return maxlen;
    }
}
