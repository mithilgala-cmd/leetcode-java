class Solution {
    public long appealSum(String s) {
        long total = 0;
        long current = 0;
        int[] last = new int[26];
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            current += i - last[c];
            last[c] = i;
            total += current;
        }
        return total;
    }
}