import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int T = Integer.parseInt(br.readLine()); // 2

		for (int i = 0; i < T; i++) {
			int n = Integer.parseInt(br.readLine()); // 5
			boolean[] rooms = new boolean[n + 1];


			for (int j = 1; j <= n; j++) {
				for (int k = j; k <= n; k += j) {
					// k번방의 상태 변경
					rooms[k] = !rooms[k];
				}
			}

			int count=0;
			for (int j = 1; j <= n; j++) {
				if(rooms[j] == true) {
					count++;
				}
			}
			sb.append(count).append("\n");
		}
		System.out.print(sb);
	}
}

