class Solution {
    public boolean isPrefixString(String s, String[] words) {


        StringBuilder compareWord=new StringBuilder();
        int i=0;
        while(compareWord.length()<s.length() && i<words.length){
            compareWord.append(words[i]);
            i++;

            if(compareWord.length()>s.length()){
                return false;
            }
        }

        return s.equals(compareWord.toString());
    }
}