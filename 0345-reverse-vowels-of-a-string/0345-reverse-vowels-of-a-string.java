class Solution {
    public String reverseVowels(String s) {
        int i = 0;
        int j = s.length() - 1;
        char [] arr = s.toCharArray();
        while(i < j) {
            if(isVowel(arr[i]) && isVowel(arr[j])) {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
            if(!isVowel(arr[i])) {
                i++;
            }
            if(!isVowel(arr[j])) {
                j--;
            }
        }
        String res = new String(arr);
        return(res);
    }
    public boolean isVowel(char ch) {
        char c = Character.toLowerCase(ch);
        if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
            return(true);
        }
        return(false);
    }
}