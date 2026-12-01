import java.util.*;

class Solution {
    int[] info;
    int answer;
    List<List<Integer>> graph;
    public int solution(int[] info, int[][] edges) {
        answer = 0;
        this.info = info;
        
        graph = new ArrayList<>();
        
        for(int i=0; i<info.length; i++){
            graph.add(new ArrayList<>());
        }
        
        for(int[] e : edges){
            graph.get(e[0]).add(e[1]);
        }
        
         dfs(0, 0, 0, new ArrayList<>());
        
        
        return answer;
    }
    
    void dfs(int start, int s, int w, List<Integer> next){
        
        if(info[start] == 0){ // 양
            s ++;
            
        }
        else { w++; };
        
        if(s <= w) return;
        answer = Math.max(answer, s);
        
        ArrayList<Integer> candidates = new ArrayList<>(next);
        
        candidates.remove(Integer.valueOf(start));
        candidates.addAll(graph.get(start));
        
        for(int i : candidates){
            dfs(i, s, w, candidates);
        }
    }
}