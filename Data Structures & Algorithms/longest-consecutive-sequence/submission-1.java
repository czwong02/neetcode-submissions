class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;

        Arrays.sort(nums);

        Stack<Integer> st = new Stack<>();

        int max = 1;
        int count = 1;

        for (int x : nums) {
            if (st.isEmpty()) {
                st.push(x);
            } 
            else if (x == st.peek()) {
                continue;
            } 
            else if (x == st.peek() + 1) {
                st.push(x);
                count++;
            } 
            else {
                max = Math.max(max, count);
                count = 1;
                st.push(x);
            }
        }

        return Math.max(max, count);
    }
}