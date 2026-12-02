class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String first=arrayToString(word1);
        String second=arrayToString(word2); 
        return first.equals(second);
    }
    public String arrayToString(String[] word){
        StringBuilder res=new StringBuilder();
        for(int i=0;i<word.length;i++){
                res.append(word[i]);
        }
        return res.toString();
    }
}