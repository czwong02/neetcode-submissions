class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> ls = new HashSet();
        for(int x:nums1) {
            for(int y:nums2) {
                if(x==y)ls.add(y);
            }
        }
        
        int[] l=new int[ls.size()];
        int i=0;
        for(Integer a: ls) {
            l[i++]=a;
        }
        
        return l;
    }
}