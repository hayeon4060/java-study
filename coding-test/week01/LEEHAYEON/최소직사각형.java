class Solution {
    public int solution(int[][] sizes) {
        // System.out.println(Arrays.toString(sizes));
        // for(int i=0; i<sizes.length; i++){
        //     System.out.println(sizes[i]);
        // // }
        // int total = 0;
        
        int std_big=0, std_sm = 0;
        
        for (int i = 0; i < sizes.length; i++) {
            
            
            std_big = Math.max(std_big , Math.max(sizes[i][0], sizes[i][1]));
            std_sm = Math.max(std_sm , Math.min(sizes[i][0], sizes[i][1]));
		}
        
        
        // std_big, std_sm = 0
        
        // for문 돌려서 small, big 나누기
        //     std_big가 크면 저장, std_sm 보다 크면 저장
        // std_big * std_sm 리턴
            
        
        
        System.out.println(std_big);
        System.out.println(std_sm);
        
        return std_big * std_sm;
    }
}