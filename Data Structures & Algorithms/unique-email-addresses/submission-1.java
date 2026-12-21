class Solution {
    public int numUniqueEmails(String[] emails) {
        Set<String> s = new HashSet<>(); // Added <> diamond operator to avoid raw type warning
        
        for (String x : emails) {
            String[] parts = x.split("@");
            String local = parts[0];
            String domain = parts[1];
            
            // 1. Handle '+' first using substring (faster & avoids regex issues)
            int plusIndex = local.indexOf('+');
            if (plusIndex != -1) {
                local = local.substring(0, plusIndex);
            }
            
            // 2. Remove dots ONLY from the local name
            local = local.replace(".", "");
            
            // 3. Recombine local + "@" + domain before adding to the Set
            s.add(local + "@" + domain);
        }
        
        return s.size();
    }
}
