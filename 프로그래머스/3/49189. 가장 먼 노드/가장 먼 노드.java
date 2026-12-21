import java.util.*;

class Solution {
    
    static ArrayList<Integer>[] graph;
    static int[] distance;
    static int maxDistance;
    
    public int solution(int n, int[][] edge) {  
        graph = new ArrayList[n + 1];
    
        for(int i = 0 ; i <= n; i++) {
            //graph.add(new ArrayList<>());
            graph[i] = new ArrayList<>();
        }
        
        for(int[] line : edge) {
            int a = line[0];
            int b = line[1];
            
            //graph.get(a).add(b);
            //graph.get(b).add(a);
            graph[a].add(b);
            graph[b].add(a);
        }
        
        distance = new int[n + 1];
        Arrays.fill(distance, -1);
        
        bfs(n);
        
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if(distance[i] == maxDistance) count++;
        }
        
        return count;
    }
    
    static void bfs(int n) {
        distance[1] = 0;
        Queue<Integer> queue = new ArrayDeque<>();
        
        queue.add(1); // 1부터 시작
        
        while(!queue.isEmpty()) {
            int cur = queue.remove(); // 현재 노드 방문
            
            // 다음 노드 예약
            for(int next : graph[cur]) {
                if(distance[next] == -1) {
                    distance[next] = distance[cur] + 1;
                    queue.add(next);
                }
            }
        }
            
        maxDistance = 0;
        for(int i = 1; i <= n; i++) {
            maxDistance = Math.max(maxDistance, distance[i]);
        }
            
    }
}