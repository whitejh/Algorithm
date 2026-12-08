import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;

// 2026.12.8
// 풀이시간: 10분
public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());

		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder()); // 최대힙(내림차순)

		while (N-- > 0) {
			int num = Integer.parseInt(br.readLine());
			if (num == 0) {
				Integer maxNum = pq.poll();
				if(maxNum == null) {
					sb.append(0).append("\n");
				} else{
					sb.append(maxNum).append("\n");
				}
			} else {
				pq.add(num);
			}
		}
		System.out.print(sb);
	}
}
