import java.util.*;

class Solution {
    
    
    boolean[] visited;
    String[][] tickets;
    String[] answer;
    
    public String[] solution(String[][] tickets) {
        this.tickets = tickets;
        visited = new boolean[tickets.length];
        
        answer = new String[tickets.length + 1];
        Arrays.sort(tickets, (a,b) -> {return a[1].compareTo(b[1]);});
        
        dfs("ICN", 0);
        
        
        return answer;
    }
    boolean found = false; 
    
    void dfs(String now, int depth){
        
        answer[depth] = now;
        if(depth == tickets.length){
            found = true;
            return;
        }
        for(int i=0; i<tickets.length; i++){
            if(visited[i]) continue;
            if(tickets[i][0].equals(now)){
                visited[i] = true;
                dfs(tickets[i][1], depth+1);
                if(found) return ;
                visited[i] = false;
            }
        }
    }
}