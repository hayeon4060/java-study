import java.util.HashSet;
import java.util.Set;
class Solution {
    static Set<Integer> set = new HashSet<>();
    static String nbs = "";
    
    public void dfs(String use, boolean[] visited) {
        // 1. return(미사용 없으면)
        
        if(isPrime(Integer.parseInt(use))){
            set.add(Integer.parseInt(use));
        }
        
//         boolean done = true;
//         for(int i=0; i<visited.length; i++){
            
//             if(visited[i] == false){done = false; break;}
//         }
//         if(done == true){return;}
        
        for(int i=0; i<visited.length; i++){
            if(visited[i] == true){continue;}
            boolean[] tmp = visited.clone();
            tmp[i] = true;
            
            dfs(use+nbs.substring(i, i+1),tmp ); 
        }
        return;
        
        
        
        
        //     2. for(미사용)
        //         dfs(사용 + a, 미사용 -a)
        //     3. 사용을 숫자로 변경
        //     4. 소수체크: 숫자를 루트숫자까지 나눠보기
        //     5. 소수면 Set에 추가? 없으면 배열 중복 체크후 추가
        // 리턴 anwer.len
        
    }
    
    public boolean isPrime(int num) {
        if(num < 2){return false;}
        for(int i=2; i * i <= num; i++){
            if(num % i == 0){return false;}
        }
        return true;
    
    }
    public int solution(String numbers) {
        nbs = numbers;
        int answer = 0;
        
        for(int i=0; i<numbers.length(); i++){
            boolean[] tmp = new boolean[numbers.length()];
            tmp[i] = true;
            dfs( numbers.substring(i, i+1),tmp );
                
        }
        
        
        
        // dfs (사용, 미사용)
        //     1. return(미사용 없으면)
        //     2. for(미사용)
        //         dfs(사용 + a, 미사용 -a)
        //     3. 사용을 숫자로 변경
        //     4. 소수체크: 숫자를 루트숫자까지 나눠보기
        //     5. 소수면 Set에 추가? 없으면 배열 중복 체크후 추가
        // 리턴 anwer.len
        
        
        
        
        
        return set.size();
    }
}