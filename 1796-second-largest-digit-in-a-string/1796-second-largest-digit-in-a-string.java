class Solution {
    public int secondHighest(String s) {

        int l = -1;
        int sec = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int n = ch - '0';
                if (n > l) {
                    sec = l;
                    l = n;
                }
                else if (n < l && n > sec) {
                    sec = n;
                }
            }
        }

        return sec;
    }
}