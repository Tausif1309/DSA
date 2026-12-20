class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
       int [] freq=new int[26];

        for(int i=0;i<word.length();i++){
            freq[word.charAt(i)-'a']++;
        }

        int sum=0;

        for(int i=0;i<chars.length();i++){
            char current= chars.charAt(i);
            
            sum=sum + Math.min(freq[current-'a'],limits[i]);
        }

        return sum;
    }
}