class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;

        int [] freq=new int[n+2];
        int max=Integer.MIN_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){

            for(int x:edges[i]){
                freq[x]++;
                if(freq[x]++>max){
                    max=freq[x];
                    ans=x;
                }
                
            }
        }
        return ans;


    }
}