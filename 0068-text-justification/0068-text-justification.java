class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result=new ArrayList<>();
        int i=0;
        while(i<words.length){
            int j=i;
            int k=0;
            StringBuilder current=new StringBuilder();
            while(k<=maxWidth && j<words.length){
                int len=words[j].length();
                if(k+len>maxWidth) break;
                k+=len;
                if(k<=maxWidth)current.append(words[j]);
                if(k<maxWidth){
                    current.append(" ");
                    k++;
                }
                j++;
            }
            if(current.charAt(current.length()-1)==' '){
                current.setLength(current.length()-1);
            }
            if(j==words.length || j-i==1){
                int spaces=maxWidth-current.length();
                while(spaces!=0){
                    current.append(" ");
                    spaces--;
                }
                result.add(current.toString());
            }else{
                result.add(justify(current,maxWidth));
            }
            i=j;
        }
        return result;
    }
    public String justify(StringBuilder str,int maxWidth){
        StringBuilder result=new StringBuilder();
        int countSpaces=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==' '){
                countSpaces++;
            }
        }
        int spaces=(maxWidth-str.length())/countSpaces;
        int rest=(maxWidth-str.length())%countSpaces;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==' '){
                int s=spaces;
                while(s!=0){
                    result.append(" ");
                    s--;
                }
                if(rest!=0){
                    result.append(" ");
                    rest--;
                }
                result.append(" ");
            }else{
                result.append(str.charAt(i));
            }
        }
        return result.toString();
    }
}