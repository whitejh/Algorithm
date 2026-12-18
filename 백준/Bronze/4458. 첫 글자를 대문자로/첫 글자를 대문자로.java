import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());

		for (int i = 0; i < N; i++) {
			String line = br.readLine();
			sb.append(Character.toUpperCase(line.charAt(0)))
				.append(line.substring(1))
				.append(("\n"));
			
		}
		System.out.print(sb);
	}
}