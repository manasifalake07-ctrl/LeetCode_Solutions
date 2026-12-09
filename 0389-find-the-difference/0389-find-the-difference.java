class Solution {
    public char findTheDifference(String s, String t) {
        int sum = 0;
        int total = 0;
        for(int i = 0 ; i < s.length() ; i++) {
            sum += (int) s.charAt(i);
        }
        for(int i = 0 ; i < t.length() ; i++) {
            total += (int) t.charAt(i);
        }
        char c = (char) (total - sum);
        return(c);
    }
}