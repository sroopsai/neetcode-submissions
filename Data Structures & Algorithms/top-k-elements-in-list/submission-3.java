class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int num : nums) {
            int updatedFreq = freqMap.getOrDefault(num, 0) + 1;
            freqMap.put(num, updatedFreq);
        }

        
        PriorityQueue<Map.Entry<Integer, Integer>> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a.getValue()));
        for(var entry : freqMap.entrySet()) {
             queue.offer(entry);
            if (queue.size() > k) queue.poll();
        
        }

       
        int[] answer = new int[k];
        int i = 0;
        while(!queue.isEmpty()) {
            answer[i] = queue.poll().getKey();
            i++;
        }
        return answer;
    }
}
