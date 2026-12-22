class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> list=new PriorityQueue<>();
        for(int num:nums){
            list.offer(num);
        }
        int c=nums.length-k;
        int i=0;
        while(i<c){
            list.poll();
            i++;
        }
        return list.poll();

    }
}