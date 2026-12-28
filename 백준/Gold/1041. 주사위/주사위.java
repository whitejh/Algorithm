import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		long N = Long.parseLong(br.readLine());
		StringTokenizer st = new StringTokenizer(br.readLine());
		int[] dice = new int[6];
		int min1 = Integer.MAX_VALUE;
		int min2 = Integer.MAX_VALUE;
		int min3 = 0;
		long count1 = (N - 2) * (N - 2) + 4 * (N - 2) * (N - 1);
		long count2 = (8 * N) - 12;
		long count3 = 4; // 4개

		for (int i = 0; i < 6; i++) {
			dice[i] = Integer.parseInt(st.nextToken());
			min1 = Math.min(min1, dice[i]);
		}
		for (int i = 0; i < 6; i++) {
			for (int j = i + 1; j < 6; j++) {
				if (i + j != 5) {                                // 두 면이 서로 마주 보는 관계인지 확인
					min2 = Math.min(min2, dice[i] + dice[j]);    // 인접한 면이라면 두 숫자의 합으로 min2 갱신
				}
			}
		}
		int a = Math.min(dice[0], dice[5]);
		int b = Math.min(dice[1], dice[4]);
		int c = Math.min(dice[2], dice[3]);
		min3 = a + b + c;

		int sum = 0;
		int max = Integer.MIN_VALUE;

		for (int i = 0; i < 6; i++) {
			sum += dice[i];
			max = Math.max(max, dice[i]);
		}

		if (N == 1) {
			System.out.println(sum - max);
		} else {
			long result = 0;
			result += count1 * min1;
			result += count2 * min2;
			result += count3 * min3;
			System.out.println(result);
		}
	}
}

/*
A = 1
B = 6
C = 5
D = 4
E = 3
F = 2

N이 2 이상일 때,
주사위 1면의 최소 숫자 = 1
인접한 2면의 최소합    = 4 (1+3)
한 꼭지점에서 만나는 3면의 최소합 = 8 (1+3+4)

3면 - 4개
2면 - 8N-12
1면 = (N-2)^2 + 4(N-2)(N-1)

 */