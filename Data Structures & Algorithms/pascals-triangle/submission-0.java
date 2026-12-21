class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ls = new ArrayList<>();
        for(int i=0; i<numRows; i++) {
            List<Integer> a=new ArrayList<>();
            for(int j=0; j<=i; j++) {
                if(j==0||j==i) {
                    a.add(1);
                } else {
                    a.add(ls.get(i-1).get(j-1) + ls.get(i-1).get(j));
                }
            }
            ls.add(a);
        }

        return ls;
    }
}