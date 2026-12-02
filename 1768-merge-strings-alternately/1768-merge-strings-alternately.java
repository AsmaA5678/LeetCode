class Solution {
    public String mergeAlternately(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();
        int min=Math.min(n,m);
        StringBuilder result=new StringBuilder();
        for(int i=0;i<min;i++){
            result.append(word1.charAt(i));
            result.append(word2.charAt(i));
        }
        if(n>m){
            for(int i=min;i<n;i++){
                result.append(word1.charAt(i));
            }
        }
        if(m>n){
            for(int i=min;i<m;i++){
                result.append(word2.charAt(i));
            }
        }
        return result.toString();
    }
}