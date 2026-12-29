import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int N = Integer.parseInt(br.readLine());
		
		for (int i = 0; i < N; i++) {
			double price = Double.parseDouble(br.readLine());
			price *= 0.8;
			String result = String.format("%.2f", price);
			sb.append("$").append(result).append("\n");
		}
		System.out.print(sb);
	}
}
