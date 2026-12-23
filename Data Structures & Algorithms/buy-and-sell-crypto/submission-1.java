class Solution {
    public int maxProfit(int[] prices) {
        int p=0;
        int t=Integer.MAX_VALUE;
        for(int x:prices) {
            t=Math.min(t, x);
            if(t<x) { 
                p=Math.max(p, x-t);
            }
        }
        return p;
    }
}
