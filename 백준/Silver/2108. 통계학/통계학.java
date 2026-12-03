import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

// 2026.12.03
// 풀이시간: 30분
public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());
		int[] arr = new int[N];
		int sum = 0;

		for (int i = 0; i < N; i++) {
			int num = Integer.parseInt(br.readLine());
			arr[i] = num;
			sum += num;
		}

		int answer1, answer2, answer4;
		int answer3 = 0;

		Arrays.sort(arr); // 오름차순 정렬 {-2, 1, 2, 3, 8}
		answer1 = (int)Math.round((double) sum / N); // 산술평균 - long 타입을 int로 변환
		answer2 = arr[N / 2]; // 중앙값
		answer4 = arr[N - 1] - arr[0]; // 범위

		int[] count = new int[8001]; // 입력되는 정수의 절댓값은 4,000을 넘지 않는다. -4000 ~ 4000
		int maxCount = 0;

		for (int num : arr) {
			count[num + 4000]++;
		}

		// 최대 등장 횟수 탐색
		for (int i = 0; i < count.length; i++) {
			if (count[i] > maxCount) {
				maxCount = count[i];
			}
		}

		// 최빈값 후보 탐색
		int found = 0;
		for (int i = 0; i < count.length; i++) {
			if (count[i] == maxCount) {
				answer3 = i - 4000;
				found++;

				if (found == 2) {
					break;
				}
			}
		}
		sb.append(answer1).append("\n").append(answer2).append("\n").append(answer3).append("\n").append(answer4);
		System.out.print(sb);
	}
}
