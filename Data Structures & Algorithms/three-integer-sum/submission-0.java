class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ls = new ArrayList<>();
        Set<List<Integer>> r=new HashSet();
        for(int i=0; i<nums.length-2; i++) {
            Set<Integer> st = new HashSet<>();
            for(int j=i+1;j<nums.length; j++) {
                int tgt = -nums[i]-nums[j];
                if(st.contains(tgt)) {
                    List<Integer> temp=Arrays.asList(
                        nums[i], nums[j], tgt
                    );

                    Collections.sort(temp);

                    r.add(temp);
                }
                st.add(nums[j]);
            }
        }
        ls.addAll(r);
        return ls;
    }
}
