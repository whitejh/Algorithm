import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		String line1 = br.readLine();
		int total1 = 0;
		st = new StringTokenizer(line1);

		for (int i = 0; i < 4; i++) {
			int score1 = Integer.parseInt(st.nextToken());
			total1 += score1;
		}

		String line2 = br.readLine();
		int total2 = 0;
		st = new StringTokenizer(line2);

		for (int i = 0; i < 4; i++) {
			int score2 = Integer.parseInt(st.nextToken());
			total2 += score2;
		}

		int result = Math.max(total1, total2);
		System.out.println(result);

	}
}
