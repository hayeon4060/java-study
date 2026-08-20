class Solution {
    static int[] nb;
    static int tg;
        
    public int dfs(int idx, int now_val) { 
        if(idx ==nb.length ){
            if(now_val == tg){return 1;}
            else{return 0;}
        }
        return dfs(idx+1, now_val+nb[idx]) + dfs(idx+1, now_val-nb[idx]);
        
        
    }
    public int solution(int[] numbers, int target) {
        nb = numbers.clone();
        tg = target;
                
        return dfs(0, 0);
    }
}