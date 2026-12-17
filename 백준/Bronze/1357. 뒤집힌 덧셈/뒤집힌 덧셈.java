import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();

		String x = st.nextToken();
		String y = st.nextToken();

		String reverseX = "";
		String reverseY = "";
		for (int i = x.length() - 1; i >= 0; i--) {
			reverseX += x.charAt(i);
		}
		for (int j = y.length() - 1; j >= 0; j--) {
			reverseY += y.charAt(j);
		}
		int X = Integer.parseInt(reverseX);
		int Y = Integer.parseInt(reverseY);

		int sum = X + Y;
		String result = String.valueOf(sum);

		String reverseResult = "";
		for (int i = result.length() - 1; i >= 0; i--) {
			reverseResult += result.charAt(i);
		}
        System.out.println(Integer.parseInt(reverseResult));

	}
}
