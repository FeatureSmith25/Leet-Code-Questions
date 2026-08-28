class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        // Store positions of all '1's
        int n = s.length();
        int[] pos = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                pos[count++] = i;
            }
        }

        // Not enough 1s
        if (count < k) {
            return "";
        }

        String ans = "";

        // Try every group of k consecutive 1s
        for (int i = 0; i + k - 1 < count; i++) {
            int start = pos[i];
            int end = pos[i + k - 1];

            String candidate = s.substring(start, end + 1);

            if (ans.isEmpty()
                    || candidate.length() < ans.length()
                    || (candidate.length() == ans.length()
                        && candidate.compareTo(ans) < 0)) {
                ans = candidate;
            }
        }

        return ans;
    }
}
