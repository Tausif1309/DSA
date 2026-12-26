class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean [] freq=new boolean[101];

        for(int i=0;i<bulbs.size();i++){
            int bulb=bulbs.get(i);
            freq[bulb]=!freq[bulb];
        }

        List<Integer> ans=new ArrayList<>();

        for(int i=1;i<freq.length;i++){
            if(freq[i]){
                ans.add(i);
            }
        }

        return ans;
    }
}