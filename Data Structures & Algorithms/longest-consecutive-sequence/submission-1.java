class Solution {
    public int longestConsecutive(int[] nums) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int i:nums){
            minHeap.add(i);
        }
        if (minHeap.isEmpty()) return 0;
        int current=1;
        int last=0;
        int prev=minHeap.poll();
        while(!minHeap.isEmpty()){
            int pol=minHeap.poll();
            if(pol==prev){
                continue;
            }else if(pol==prev+1){
                current++;
            }else{
                last=Math.max(last,current);
                current=1;
            }
            prev=pol;
        }
        return Math.max(current,last);
    }
}
