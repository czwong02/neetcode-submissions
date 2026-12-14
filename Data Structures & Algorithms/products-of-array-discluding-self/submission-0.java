class Solution {
    public int[] productExceptSelf(int[] nums) {
        int t=1, z=0;
        for(int x:nums){
            if(x!=0)t*=x;
            else z++;
        }

        if(z>1)return new int[nums.length];

        int[] r=new int[nums.length];
        for(int i=0; i<nums.length; i++) {
            if(z>0) r[i] = nums[i]==0 ? t:0;
            else r[i]=t/nums[i];
        }
        return r;

    }
}  
