class Solution {
    public int maxArea(int[] heights) {
        int l=0;
        int h=heights.length-1;
        int r=0;
        while(l<h) {
            int a=Math.min(heights[l], heights[h]) *(h-l);
            r=Math.max(r, a);
            if(heights[l]>heights[h]) h--;
            else l++;
        }
        return r;
    }
}
