class Solution {
    public int longestConsecutive(int[] nums) {
        Map<Integer, Integer> mp = new HashMap<>();
        int r=0;
        for(int x:nums) {
            if(!mp.containsKey(x)) {
                mp.put(x, mp.getOrDefault(x - 1, 0) + mp.getOrDefault(x + 1, 0) + 1);
                mp.put(x - mp.getOrDefault(x - 1, 0), mp.get(x));
                mp.put(x + mp.getOrDefault(x + 1, 0), mp.get(x));
                r = Math.max(r, mp.get(x));
            } else {
                continue;
            }
        }
        return r;
    }
}
