import java.util.LinkedList;
import java.util.Queue;
import java.util.Arrays;


class Solution {

    static class Qn{
        String begin;
        int val;
        Qn(String begin, int val){
            this.begin = begin;
            this.val = val;
        }
    }

    public boolean CompStr(String ori, String comp) {
        int t = 0;
        for(int i =0; i<ori.length(); i++){
            if(ori.charAt(i) != comp.charAt(i)){
                t++; 
                if(t>1){return false;}
            }
            
        }
        return t==1;
    }
    public int solution(String begin, String target, String[] words) {
        
        int[] dist = new int[words.length];
        int target_idx = Arrays.asList(words).indexOf(target); 
        if(target_idx ==-1 ){return 0;}
        
        Queue<Qn> que = new LinkedList<>(); //start글자, 현재값
        que.offer(new Qn(begin, 0));
              
        
        while(!que.isEmpty()){
            Qn now_q = que.poll();            // 큐 뽑기
            String str_st = now_q.begin;
            int now_val = now_q.val;
                
            
            for(int i=0; i<words.length; i++){
                
                if(!CompStr(str_st, words[i])){continue;} // 변경 불가해 ㅜ   
                if(dist[i] != 0 && dist[i] < now_val+1){continue;}
                
                que.offer(new Qn(words[i], now_val+1));
                dist[i] = now_val+1;                    
            }
        }
        // System.out.println(Arrays.toString(dist));
        // System.out.println(dist[target_idx]);
        return dist[target_idx] ;
    }
}