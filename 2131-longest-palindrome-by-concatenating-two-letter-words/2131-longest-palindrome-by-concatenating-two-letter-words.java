class Solution {
    public int longestPalindrome(String[] words) {
        HashMap<String,Integer> map=new HashMap<>();
        int result=0;
        for(String word:words){
            if(map.containsKey(word) && map.get(word)>0){
                result+=4;
                map.put(word,map.get(word)-1);
            }else{
                StringBuilder reverse=new StringBuilder();
                reverse.append(word.charAt(1));
                reverse.append(word.charAt(0));
                map.put(reverse.toString(),map.getOrDefault(reverse.toString(),0)+1);
            }
        }
        for(String word:map.keySet()){
            if(map.get(word)>0 && word.charAt(0)==word.charAt(1)){
                result+=2;
                break;
            }
        }
        return result;
    }
}