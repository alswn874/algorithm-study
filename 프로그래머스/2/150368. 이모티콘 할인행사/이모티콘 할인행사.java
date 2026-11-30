import java.util.*;

class Solution {
    int[] permu;
    int[][] users;
    int[] emoticons;
    int[] answer;
    public int[] solution(int[][] users, int[] emoticons) {
        answer = new int[2];
        permu = new int[emoticons.length];
        this.users = users;
        this.emoticons = emoticons;
        
        permutation(0);
        return answer;
    }
    
    void permutation(int depth){
        if(depth >= permu.length){
            int cnt = 0;
            int sales = 0;
            
            for(int[] user: users){
                int sum = 0;
                for(int e=0; e<emoticons.length; e++){
                    if(permu[e] < user[0]) continue;
                    sum += (100 - permu[e]) * emoticons[e] / 100;
                }
                
                if(sum >= user[1]){
                    cnt ++;
                }
                else{
                    sales += sum;
                }
            }
            if(answer[0] < cnt || (answer[0] == cnt && answer[1] < sales)){
                answer[0] = cnt;
                answer[1] = sales;
                // System.out.println(Arrays.toString(permu) + ", " + cnt + " " + sales);
            }
            return;
        }
        for(int i=1; i<=4; i++){
            permu[depth] = i * 10;
            permutation(depth+1);
        }
    }
}