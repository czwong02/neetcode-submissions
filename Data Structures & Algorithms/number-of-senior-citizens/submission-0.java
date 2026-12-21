class Solution {
    public int countSeniors(String[] details) {
        int c=0;
        for(String x: details) {
            int a=Integer.parseInt(x.substring(11,13));
            if(a>60)c++;
        }
        return c;
    }
}