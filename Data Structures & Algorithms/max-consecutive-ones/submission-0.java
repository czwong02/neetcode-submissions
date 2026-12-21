class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int s=0;
        int m=0;
        for(int i:nums) {
            if(i==0) {
                s=0;
            } else {
                s++;
                m=Math.max(m,s);
            }
        }
        return m;
    }
}