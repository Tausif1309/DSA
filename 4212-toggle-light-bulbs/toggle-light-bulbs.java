class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int [] freq =new int[101];

        if(bulbs.size()==1){
            return bulbs;
        }

        List<Integer> ans=new ArrayList<>();

        for(int i=0;i<bulbs.size();i++){
            int current=bulbs.get(i);
            if(freq[current]==1){
                freq[current]=0;
                ans.remove(Integer.valueOf(current));
                continue;
            }
            freq[current]=1;
            if(!ans.contains(current)){
                ans.add(current);
            }
        }

        Collections.sort(ans);
        return ans;
    }
}