class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxlength = 0;
        for(int i = 0 ; i < s.length() ; i++) {
            StringBuilder sb = new StringBuilder();
            for(int j = i ; j < s.length() ; j++) {
                if(sb.indexOf(String.valueOf(s.charAt(j))) == -1) {
                    sb.append(s.charAt(j));
                    maxlength = Math.max(maxlength , sb.length());
                } else {
                    break;
                }
            }
        }
        return(maxlength);
    }
}