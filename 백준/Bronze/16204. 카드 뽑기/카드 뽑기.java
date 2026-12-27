import java.io.IOException;
import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());

		System.out.println(Math.min(M, K) + Math.min((N - M), (N - K)));
		// 둘 다 O인 카드 최대 개수 + 둘다 X인 카드 최대 개수
	}
}
