import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		String S = br.readLine(); // 알파벳 소문자
		int[] arr = new int[26]; // 1 ~ 26
		Arrays.fill(arr, 0);

		for (int i = 0; i < S.length(); i++) {
			char c = S.charAt(i);
			int idx = c - 'a';
			arr[idx]++;
		}

		for (int j : arr) {
			sb.append(j).append(" ");
		}
		System.out.print(sb);
	}
}
