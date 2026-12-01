class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result=new ArrayList<>();
        int i=0;
        while(i<words.length){
            int j=words[i].length();
            int k=i;
            StringBuilder current=new StringBuilder();
            while(k<words.length && j<=maxWidth){
                current.append(words[k]);
                k++;
                j++;
                if(k<words.length)j+=words[k].length();     
                if(j<=maxWidth && k<words.length) current.append(" ");
            }
            if (k == words.length) {                                          // fix 3: last line
                while (current.length() < maxWidth) current.append(" ");
                result.add(current.toString());
            } else {
                result.add(justify(current, maxWidth));
            }
            i=k;
        }
        return result;
    }
    public String justify(StringBuilder current,int maxWidth){
        StringBuilder result=new StringBuilder();
        int size=current.length();
        int spaces=maxWidth-size;
        int spacesCount=0;
        for(int i=0;i<current.length();i++){
            if (current.charAt(i) == ' ' && (i == 0 || current.charAt(i - 1) != ' ')) {
                spacesCount++;
            }
        }
        if(spacesCount!=0){
            int x=spaces/spacesCount;
            int rest=spaces%spacesCount;
            for(int i=0;i<current.length();i++){
                if(current.charAt(i)!=' '){
                    result.append(current.charAt(i));
                }else{
                    int a=x+1;
                    while(a!=0){
                        result.append(" ");
                        a--;
                    }
                    if(rest>0){
                        result.append(" ");
                        rest--;
                    }
                }
            }
        }else{
            result=current;
            while(spaces!=0){
                result.append(" ");
                spaces--;
            }
        }
        
        return result.toString();
    }
}