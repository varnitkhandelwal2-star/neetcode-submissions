class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] road = new int[1001] ;
        int sum = 0 ;
            for(int[] trip : trips) {
            road[trip[1]] += trip[0]  ;
            road[trip[2]] -= trip[0]  ;
    }
        for(int i =0 ; i<1001 ; i++){
            sum = sum+road[i] ;
            if(sum>capacity ) return false ;
        }
        return true ;
    }
}