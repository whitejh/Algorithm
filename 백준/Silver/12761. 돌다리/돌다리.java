import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int[] distance;
	static int A, B, N, M;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		A = Integer.parseInt(st.nextToken());
		B = Integer.parseInt(st.nextToken());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		distance = new int[100001];
		Arrays.fill(distance, -1);

		int result = bfs(N); // 시작 위치 N
		System.out.print(result);
	}

	static int bfs(int N) {
		Queue<Integer> q = new ArrayDeque<>();
		distance[N] = 0;
		q.offer(N);

		while (!q.isEmpty()) {
			int cur = q.poll();

			if (cur == M) {
				return distance[cur];
			}

			int[] nextPosition = {
				cur + 1,
				cur - 1,
				cur + A,
				cur - A,
				cur + B,
				cur - B,
				cur * A,
				cur * B
			}; // 실제 다음 위치를 저장

			for (int next : nextPosition) {
				if (next >= 0 && next <= 100000) {
					if (distance[next] == -1) {
						distance[next] = distance[cur] + 1;
						q.offer(next);
					}
				}

			}
		}
		return -1;
	}
}
