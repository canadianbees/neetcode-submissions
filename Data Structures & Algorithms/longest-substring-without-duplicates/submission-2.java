class Solution {
    public int lengthOfLongestSubstring(String s) {

        if(s.length() < 1){
            return 0;
        }

        int left = 0;
        int[] last_seen =  new int[128];
        java.util.Arrays.fill(last_seen, -1);

        int maxLen = Integer.MIN_VALUE;

        /*
            zxyz[xyz]
        */

        for(int right = 0; right < s.length(); right++){
            char curr = s.charAt(right);

            if(last_seen[curr] >= left){
                left = last_seen[curr] + 1;
            }

            last_seen[curr] = right;

            maxLen = Math.max(maxLen, right - left+1);
        }


        return maxLen;

    }
}
