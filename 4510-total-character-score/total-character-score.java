class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> map=new HashMap<>();

        for(int i=0;i<word.length();i++){
            map.put(word.charAt(i),map.getOrDefault(word.charAt(i),0)+1);
        }

        int sum=0;

        for(int i=0;i<chars.length();i++){
            char current= chars.charAt(i);
            if(map.containsKey(current)){

                int diff=limits[i]-map.get(current);

                if(diff>0){
                    sum=sum+map.get(current);
                }
                else if(sum==0){
                    sum=sum+limits[i];
                }
                else{
                    sum=sum+limits[i];
                }
            }
        }

        return sum;
    }
}