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

		int reverseX = Integer.parseInt(new StringBuilder(x).reverse().toString());
		int reverseY = Integer.parseInt(new StringBuilder(y).reverse().toString());

		int sum = reverseX + reverseY;
		String reverseSum = new StringBuilder(String.valueOf(sum)).reverse().toString();

		System.out.println(Integer.parseInt(reverseSum));
	}
}
