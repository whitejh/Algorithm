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
			char[] arr = line.toCharArray();
			arr[0] = Character.toUpperCase(arr[0]);
			line = String.valueOf(arr);
			sb.append(line).append("\n");
		}
		System.out.print(sb);
	}
}
