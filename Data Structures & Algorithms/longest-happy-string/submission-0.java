class Solution {
    public String longestDiverseString(int a, int b, int c) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((x,y) -> y[1]-x[1]) ; 
        if(a > 0) maxHeap.add(new int[]{'a', a});
        if(b > 0) maxHeap.add(new int[]{'b', b});
        if(c > 0) maxHeap.add(new int[]{'c', c});

        StringBuilder result = new StringBuilder() ;

        while (!maxHeap.isEmpty()) {
        int[] top = maxHeap.poll();

        if(result.length() >= 2 && 
        result.charAt(result.length()-1) == (char)top[0] && 
        result.charAt(result.length()-2) == (char)top[0]) {
            
            // skip karo, second lo
            int[] second = maxHeap.poll();
            if(second == null) break;  // koi option nahi → stop
            
            result.append((char) second[0]);
            // top wapas daalo
            maxHeap.add(top);
            // second ki freq kam karo
            if(second[1]-1 > 0) maxHeap.add(new int[]{second[0], second[1]-1});

        } else {
            result.append((char) top[0]);
            if(top[1]-1 > 0) maxHeap.add(new int[]{top[0], top[1]-1});
}           
        }

        return result.toString() ;
    }
}