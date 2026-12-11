class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result=new ArrayList<>();
        int i=0;
        while(i<words.length){
            //pack words
            int j=i;
            int letters=0;
            while(j<words.length && letters+(j-i)+words[j].length()<=maxWidth){
                letters+=words[j].length();
                j++;
            }
            //decide
            int count=j-i;
            boolean leftJustify=false;
            if(count==1 || j==words.length){
                leftJustify=true;
            }

            //build
            StringBuilder current=new StringBuilder();
            if(leftJustify){
                for(int t=i;t<j;t++){
                    current.append(words[t]);
                    if(t<j-1) current.append(" ");
                }
                while(current.length()<maxWidth){
                    current.append(" ");
                }
            }else{
                int gaps=count-1;
                int spaces=maxWidth-letters;
                int eachGap=spaces/gaps;
                int extraSpaces=spaces%gaps;
                for(int t=i;t<j;t++){
                    current.append(words[t]);
                    if(t<j-1) current.append(" ".repeat(eachGap));
                    if(extraSpaces>0){
                        current.append(" ");
                        extraSpaces--;
                    }
                }
            }
            result.add(current.toString());
            i=j;
        }
        return result;

    }
}