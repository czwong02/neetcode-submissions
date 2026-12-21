class Solution {
    public int lengthOfLastWord(String s) {
        int l=s.length()-1;
        while(s.charAt(l)==' ') {
            l--;
        }
        int c=0;
        while(l>=0&&s.charAt(l)!=' ') {
            l--;
            c++;
        }
        return c;
    }
}