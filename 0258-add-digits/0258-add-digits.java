class Solution {
    public int addDigits(int num) {
        int number=num;
        while(number>=10){
            int current=number;
            int count=0;
            while(current!=0){
                count+=current%10;
                current=current/10;
            }
            number=count;
        }
        return number;
        
    }
}