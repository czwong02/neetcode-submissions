class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap();
        for(int x: nums) {
            mp.put(x, mp.getOrDefault(x, 0) +1);
        }
        List<int[]> ar=new ArrayList();
        for(Map.Entry<Integer, Integer> en: mp.entrySet()) {
            ar.add(new int[] { en.getValue(), en.getKey() });
        }

        ar.sort((a,b)-> b[0]-a[0]);

        int[] ls=new int[k];
        for(int i=0; i<k; i++) {
            ls[i]=ar.get(i)[1];
        }
        return ls;
    }
}
