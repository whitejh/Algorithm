import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());

		int max = 0;
		int count = 0;

		int[] arr = new int[N + 1];
		for (int i = 1; i <= N; i++) {
			arr[i] = Integer.parseInt(br.readLine());
			if (arr[i] > max) {
				count++;
				max = arr[i];
			}

		}
		System.out.println(count);
		max = 0;
		count = 0;

		for (int i = N; i >= 1; i--) {
			if (arr[i] > max) {
				count++;
				max = arr[i];
			}
		}
		System.out.println(count);
	}
}
