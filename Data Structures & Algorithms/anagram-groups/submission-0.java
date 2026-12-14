class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> r=new HashMap<>();

        for(String x: strs) {
            char[] a=x.toCharArray();
            Arrays.sort(a);
            String s= new String(a);
            r.putIfAbsent(s, new ArrayList());
            r.get(s).add(x);
        }
        return new ArrayList<>(r.values());
    }

    
}
