import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		String line;
		while ((line = br.readLine()) != null) {
			int a = 0; //소문자
			int b = 0; //대문자
			int c = 0; //숫자
			int d = 0; //공백
			for (int i = 0; i < line.length(); i++) {
				char ch = line.charAt(i);
				if (ch >= 'A' && ch <= 'Z') { // 대문자
					b++;
				} else if (ch >='a' && ch <= 'z') {
					a++;
				} else if (ch >= '0' && ch <= '9') {
					c++;
				} else if (ch == ' ') {
					d++;
				}
			}
			sb.append(a).append(" ")
				.append(b).append(" ")
				.append(c).append(" ").
				append(d).append("\n");
		}
		System.out.print(sb);
	}
}
