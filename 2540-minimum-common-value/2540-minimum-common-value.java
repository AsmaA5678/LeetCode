class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            set.add(nums1[i]);
        }
        int min=Integer.MAX_VALUE;
        for(int num:nums2){
            if(set.contains(num)){
                min=Math.min(min,num);
            }
        }
        return min==Integer.MAX_VALUE?-1:min;
    }
}