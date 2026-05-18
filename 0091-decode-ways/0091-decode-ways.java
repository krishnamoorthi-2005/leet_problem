class Solution {
    public int numDecodings(String s) {
        HashMap <Integer,String> hi = new HashMap<>();
        for(char ch ='A';ch <= 'Z';ch++){
            hi.put(ch - 'A'+1,String.valueOf(ch));
        }
                if(s.charAt(0) == '0'){
            return 0;
        }

        int n = s.length();

        // dp[i] = number of ways till index i
        int[] dp = new int[n + 1];

        dp[0] = 1;
        dp[1] = 1;

        for(int i = 2; i <= n; i++){

            // Take one digit
            int oneDigit = Integer.parseInt(s.substring(i - 1, i));

            // Take two digits
            int twoDigit = Integer.parseInt(s.substring(i - 2, i));

            // Check single digit valid (1-9)
            if(oneDigit >= 1){
                dp[i] += dp[i - 1];
            }

            // Check two digits valid (10-26)
            if(twoDigit >= 10 && twoDigit <= 26){
                dp[i] += dp[i - 2];
            }
        }

        return dp[n];
    }
}