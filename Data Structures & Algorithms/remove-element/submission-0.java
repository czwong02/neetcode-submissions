class Solution {
    public int removeElement(int[] nums, int val) {
        int c=0;
        for(int x:nums) {
            if(x!=val) nums[c++]=x;
        }
        return c;
    }
}