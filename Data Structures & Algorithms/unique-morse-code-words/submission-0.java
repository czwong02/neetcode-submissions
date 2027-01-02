class Solution {
    Map<Character, String> mp = new HashMap();

    public int uniqueMorseRepresentations(String[] words) {
        mp.put('a', ".-");
        mp.put('b', "-...");
        mp.put('c', "-.-.");
        mp.put('d', "-..");
        mp.put('e', ".");
        mp.put('f', "..-.");
        mp.put('g', "--.");
        mp.put('h', "....");
        mp.put('i', "..");
        mp.put('j', ".---");
        mp.put('k', "-.-");
        mp.put('l', ".-..");
        mp.put('m', "--");
        mp.put('n', "-.");
        mp.put('o', "---");
        mp.put('p', ".--.");
        mp.put('q', "--.-");
        mp.put('r', ".-.");
        mp.put('s', "...");
        mp.put('t', "-");
        mp.put('u', "..-");
        mp.put('v', "...-");
        mp.put('w', ".--");
        mp.put('x', "-..-");
        mp.put('y', "-.--");
        mp.put('z', "--..");

        Set<String> st=new HashSet();
        int r=0;
        for(String x: words) {
            if(!st.contains(convert(x))) {
                r++;
            }

            st.add(convert(x));
        }
        return r;
    }

    public String convert(String x) {
        String t="";
        for(char y: x.toCharArray()) {
            t+=mp.get(y);
        }
        return t;
    }
}
