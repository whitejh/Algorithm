import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 2026.12.23(수)
public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());

		StringTokenizer st = new StringTokenizer(br.readLine());
		int count = 0;
		int nextMilk = 0;
		int[] arr = new int[N + 1];

		for (int i = 0; i < N; i++) {
			int num = Integer.parseInt(st.nextToken());
			arr[i] = num;
		}
		for (int i = 0; i < N; i++) {
			if (arr[i] == nextMilk) {
				count++;

				if(nextMilk == 0) {
					nextMilk = 1;
				} else if(nextMilk == 1) {
					nextMilk = 2;
				} else if(nextMilk == 2) {
					nextMilk = 0;
				}
			}
		}
		System.out.print(count);
	}
}
