class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> list=new PriorityQueue<>(Comparator.reverseOrder());
        for(int num:nums){
            list.offer(num);
        }
        int i=0;
        while(i<k-1){
            list.poll();
            i++;
        }
        return list.poll();

    }
}