class Solution {
    public int mostFrequentEven(int[] nums) {
        int ans = -1;
        int maxfreq = 0;
        for(int n : nums) {
            if(n % 2 == 0) {
                int count = 0;
                int candidate = n;
                for(int num : nums) {
                    if(candidate == num) {
                        count++;
                    }
                }
                if(count > maxfreq) {
                    maxfreq = count;
                    ans = candidate;
                } else if(count == maxfreq) {
                    ans = Math.min(ans , candidate);
                } 
            }
        } 
        return(ans);
    }
}