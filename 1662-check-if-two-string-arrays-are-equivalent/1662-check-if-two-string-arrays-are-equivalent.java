class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String first=arrayToString(word1);
        String second=arrayToString(word2); 
        return first.equals(second);
    }
    public String arrayToString(String[] word){
        StringBuilder res=new StringBuilder();
        for(int i=0;i<word.length;i++){
            for(int j=0;j<word[i].length();j++){
                res.append(word[i].charAt(j));
            }
        }
        return res.toString();
    }
}