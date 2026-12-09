class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result=new ArrayList<>();
        int i=0;
        while(i<words.length){
            int letters=0;
            int j=i;
            //pack wich words go on this line
            while(j<words.length && letters+(j-i)+words[j].length()<=maxWidth){
                letters+=words[j].length();
                j++;
            }
            //decide what kind last line or one word or justify
            int count=j-i;
            boolean leftAlign=(j==words.length) || count==1;

            //build justify
            StringBuilder current=new StringBuilder();
            if(leftAlign){
                for(int t=i;t<j;t++){
                    current.append(words[t]);
                    if(t<j-1) current.append(' ');
                }
                while(current.length()<maxWidth) current.append(' ');
            }else{
                int gaps=count-1;
                int spaces=maxWidth-letters;
                int each=spaces/gaps;
                int extra=spaces%gaps;
                for(int t=i;t<j;t++){
                    current.append(words[t]);
                    if(t<j-1){
                        current.append(" ".repeat(each));
                        if(extra>0){
                            current.append(" ");
                            extra--;
                        }
                    }        
                }
            }
            result.add(current.toString());
            i=j;
        } 
        return result;
    }
}