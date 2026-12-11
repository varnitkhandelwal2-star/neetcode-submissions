class Solution {
    public int findJudge(int n, int[][] trust) {
        HashMap<Integer , Integer> map1 = new HashMap<>() ;
         HashMap<Integer , Integer> map2 = new HashMap<>() ;
        for (int[] i : trust){
            map2.put(i[0],map2.getOrDefault(i[0],0)+1) ;
            map1.put(i[1],map1.getOrDefault(i[1],0)+1) ;
        }

        for(int j=1 ; j<=n ; j++) {
            if(map2.getOrDefault(j,0)==0 && map1.getOrDefault(j,0) == n-1){
                return j ;
            }
        }
        return -1 ;
    }
}