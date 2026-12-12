class Solution {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        int maxKey=0;
        int size=0;
        for(int i=nums.size()-1;i>=0;i--){
            for(int j=0;j<nums.get(i).size();j++){
                map.computeIfAbsent(i+j,k->new ArrayList<>()).add(nums.get(i).get(j));
                size++;
                maxKey=Math.max(maxKey,i+j);
            }
        }
        
        int[] ans = new int[size];
        int index=0;
        for (int i = 0; i <= maxKey; i++) {
            for(int j=0;j<map.get(i).size();j++){
                ans[index]=map.get(i).get(j);
                index++;
            }
        }
        return ans;    
    }
}