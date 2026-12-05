class Solution {
    public String reorganizeString(String s) {
        
        HashMap<Character,Integer> map = new HashMap<>();
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> b[1]-a[1]);

        for(char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int n = s.length();
        int freq = Collections.max(map.values());

        if(freq > (n+1)/2) return "";

        for(char c : map.keySet()) {
            maxHeap.add(new int[]{c, map.get(c)});
        }

        StringBuilder result = new StringBuilder();
        
        while(maxHeap.size() > 1) {
            int[] first = maxHeap.poll();
            int[] second = maxHeap.poll();

            result.append((char) first[0]);
            result.append((char) second[0]);

            if(first[1] - 1 > 0) maxHeap.add(new int[]{first[0], first[1]-1});
            if(second[1] - 1 > 0) maxHeap.add(new int[]{second[0], second[1]-1});
        }

        if(!maxHeap.isEmpty()) {
            result.append((char) maxHeap.poll()[0]);
        }

        return result.toString();
    }
}