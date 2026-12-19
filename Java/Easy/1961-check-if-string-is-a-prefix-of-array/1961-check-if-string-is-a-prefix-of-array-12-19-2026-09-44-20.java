class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int sLen = s.length();

        for (String word : words) {
            if (i + word.length() > sLen) {
                return false;
            }
            for (int j = 0; j < word.length(); j++) {
                if (s.charAt(i) != word.charAt(j)) {
                    return false;
                }
                i++;
            }
            if (i == sLen) {
                return true;
            }
        }
        return false;
    }
}