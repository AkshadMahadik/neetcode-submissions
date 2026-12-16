class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> track=new HashMap<>();
        int[] ans=new int[k];
        for(int i:nums){
            track.put(i,track.getOrDefault(i,0)+1);
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>(
            (a, b) -> track.get(a) - track.get(b)
        );

        for (int num : track.keySet()) {
            heap.add(num);
            if (heap.size() > k) {
                heap.poll();
            }
        }


        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = heap.poll();
        }

        return result;

    }
}
