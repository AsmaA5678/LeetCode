class Solution {
    public int longestPalindrome(String[] words) {
        int result=0;
        HashMap<String,Integer> count=new HashMap<>();
        for(int i=0;i<words.length;i++){
            if(count.containsKey(words[i]) && count.get(words[i])!=0){
                result+=4;
                count.put(words[i],count.get(words[i])-1);
            }else{
                StringBuilder reverse=new StringBuilder();
                for(int j=1;j>=0;j--){
                    reverse.append(words[i].charAt(j));
                }
                count.put(reverse.toString(),count.getOrDefault(reverse.toString(),0)+1);
            }
        }
        for(int i=0;i<words.length;i++){
            if(count.containsKey(words[i]) && count.get(words[i])!=0 && words[i].charAt(0)==words[i].charAt(1)){
                result+=2;
                break;
            }
        }
        return result;
        
    }
}