import java.util.*;

class Solution {
    class Edge{
        int w;
        int v;
        
        Edge(int v, int w){
            this.v = v;
            this.w = w;
        }
    }
    public int solution(int N, int[][] road, int K) {
        int answer = 0;
        
        List<Edge>[] edges = new ArrayList[N+1];
        
        for(int i=1; i<=N; i++){
            edges[i] = new ArrayList<Edge>();
        }
        for(int[] r : road){
            edges[r[0]].add(new Edge(r[1], r[2]));
            edges[r[1]].add(new Edge(r[0], r[2]));
        }
        
        boolean[] visited = new boolean[N+1];
        
        int[] dist = new int[N+1];
        
        Arrays.fill(dist, 987654321);
        
        PriorityQueue<Edge> pq = new PriorityQueue<>((a,b) -> a.w - b.w);
        
        for(Edge e : edges[1]){
            pq.offer(e);
        };
        dist[1] = 0;
        visited[1] = true;
        
        while(!pq.isEmpty()){
            Edge cur = pq.poll();
            System.out.println(cur.w + " " + cur.v);
            if(visited[cur.v]) continue;
            
            visited[cur.v] = true;
            dist[cur.v] = cur.w;
            
            for(Edge e : edges[cur.v]){
                if(visited[e.v]) continue;
                pq.offer(new Edge(e.v, cur.w + e.w));
            }
        }
        
        
        for(int i=1; i<=N; i++){
            if(dist[i] <= K) answer++;
        }
        
        
        
        return answer;
    }
}