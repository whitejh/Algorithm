import java.util.*;

class Solution {
    ArrayList<Integer>[] graph;
    int[] distance;
    
    public int solution(int n, int[][] edge) {  
        graph = new ArrayList[n + 1];
    
        for(int i = 0 ; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        
        for(int[] line : edge) {
            int a = line[0];
            int b = line[1];
            graph[a].add(b);
            graph[b].add(a);
        }
        
        distance = new int[n + 1];
        Arrays.fill(distance, -1);
        
        int maxDistance = bfs();
        
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if(distance[i] == maxDistance) {
                count++;
            }
        }
        return count;
    }
    
    int bfs() {
        Queue<Integer> queue = new ArrayDeque<>();
        
        distance[1] = 0;
        queue.offer(1); // 1부터 시작
        
        int maxDistance = 0;
        
        while(!queue.isEmpty()) {
            int cur = queue.poll(); // 현재 노드 방문
            
            for(int next : graph[cur]) { // 다음 노드 예약
                if(distance[next] == -1) {
                    distance[next] = distance[cur] + 1;
                    maxDistance = Math.max(maxDistance, distance[next]);
                    queue.offer(next);
                }
            }
        }
        return maxDistance;
    }
}