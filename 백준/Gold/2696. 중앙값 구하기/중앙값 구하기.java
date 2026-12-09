import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());

		while (T-- > 0) {
			int cnt = Integer.parseInt(br.readLine());
			PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // 최소힙: 가장 작은 숫자 우선
			PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // 최대 힙: 가장 큰 숫자 우선

			// 중앙값의 총개수
			sb.append(cnt / 2 + 1).append('\n');
			int outputCount = 0;

			StringTokenizer st = new StringTokenizer(br.readLine());

			for (int i = 0; i < cnt; i++) {
				if (!st.hasMoreTokens()) {
					st = new StringTokenizer(br.readLine());
				}
				int num = Integer.parseInt(st.nextToken());

				// 1. 두 힙의 크기를 비교하여 숫자 삽입
				if (maxHeap.size() == minHeap.size()) {
					// 최대 힙에 삽입
					maxHeap.add(num);
				} else {
					// 최소 힙에 삽입
					minHeap.add(num);
				}

				// 2. 두 힙의 대소관계가 잘못되었다면 교환
				if (!minHeap.isEmpty() && maxHeap.peek() > minHeap.peek()) {
					// 두 힙의 루트 원소를 제거하고 서로 교환
					int maxNum = maxHeap.poll();
					int minNum = minHeap.poll();

					minHeap.add(maxNum);
					maxHeap.add(minNum);
				}

				// 3. 홀수번째 입력이라면 중앙값 출력
				if (i % 2 == 0) {
					// 중앙값 출력
					sb.append(maxHeap.peek()).append(' ');
					outputCount++;

					// 중앙값 10개마다 줄바꿈
					if (outputCount % 10 == 0) {
						sb.append('\n');
					}
				}
			}

			// 마지막 줄에 중앙값이 10개 미만인 경우
			if (outputCount % 10 != 0) {
				sb.append('\n');
			}
		}
		System.out.println(sb);
	}
}

// 중앙값: 숫자들을 오름차순으로 정렬했을 때 가운데 위치한 값