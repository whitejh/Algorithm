import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 2026.12.03
public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		char[][] arr = new char[5][15]; // 5행 15열

		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 15; j++) {
				arr[i][j] = ' ';
			}
		}

		for (int i = 0; i < 5; i++) { // 세로로 탐색
			char[] text = br.readLine().toCharArray();
			for (int j = 0; j < text.length; j++) {
				arr[i][j] = text[j];
			}
		}

		for (int i = 0; i < 15; i++) {
			for (int j = 0; j < 5; j++) {
				if(arr[j][i] != ' ')
					sb.append(arr[j][i]);
			}
		}
		System.out.print(sb);
	}
}
