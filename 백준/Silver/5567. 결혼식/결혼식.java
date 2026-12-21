import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int n, m;
	static ArrayList<Integer>[] graph;
	//static boolean[] visited;
	static int[] distance; // 방문 체크 + 거리 기록

	// distance[i] == -1 -> 아직 방문하지 않음
	// distance[i] == 0 -> 상근 (본인)
	// distance[i] == 1 -> 상근이 친구
	// distance[i] == 2 -> 상근이 친구의 친구

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		n = Integer.parseInt(br.readLine());
		m = Integer.parseInt(br.readLine());

		graph = new ArrayList[n + 1];
		for (int i = 1; i <= n; i++) {
			graph[i] = new ArrayList<>();
		}
		StringTokenizer st;

		for (int i = 1; i <= m; i++) {
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			graph[a].add(b);
			graph[b].add(a);
		}

		distance = new int[n + 1];
		Arrays.fill(distance, -1);
		bfs();

		int count = 0;
		for (int i = 1; i <= n; i++) {
			if (distance[i] == 1 || distance[i] == 2) {
				count++;
			}
		}
		System.out.print(count);
	}

	static void bfs() {
		Queue<Integer> q = new ArrayDeque<>();
		q.offer(1);
		distance[1] = 0; // 1번이 상근이니까 시작거리는 0

		while (!q.isEmpty()) {
			int cur = q.poll();

			for (int next : graph[cur]) {
				if (distance[next] == -1) {
					distance[next] = distance[cur] + 1;
					q.offer(next);
				}
			}
		}
	}
	/*
	아직 방문하지 않은 친구라면
	현재 사람보다 거리를 1 증가시켜 기록하고
	앞으로 탐색하기 위해 Queue에 넣는다.
	 */
}
/*
1번에서
거리 1 + 거리 2까지만 탐색 -> bfs
 */