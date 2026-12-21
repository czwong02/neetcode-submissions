class Solution {
    public List<String> stringMatching(String[] words) {
        List<String> ls = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words.length; j++) {
                if (i != j && words[j].contains(words[i])) {
                    ls.add(words[i]);
                    break; // Stop once we know words[i] is a substring
                }
            }
        }
        return ls;
    }
}
