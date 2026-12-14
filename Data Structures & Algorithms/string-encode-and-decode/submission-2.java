class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb1=new StringBuilder();
        StringBuilder sb2=new StringBuilder();
        sb2.append("#");
        for(String s: strs) {
            sb1.append(s.length()+",");
            sb2.append(s);
        }
        sb1.append(sb2.toString());
        return new String(sb1);
    }

    public List<String> decode(String str) {
        List<String> ls = new ArrayList();
        String[] t=str.split("#", 2);
        if (t.length < 2 || t[0].isEmpty()) return ls;
        String s=t[1];
        String[] a=t[0].split(",");
        int start = 0;

        for (String len : a) {
            int length = Integer.parseInt(len);

            ls.add(s.substring(start, start + length));

            start += length;
        }

        return ls;
    }
}
