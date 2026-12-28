import java.util.*;
import java.io.*;

// 2026.12.28(월)
// 구현 + 정렬
public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int x = Integer.parseInt(st.nextToken()); // 가로 길이 x
		int y = Integer.parseInt(st.nextToken()); // 세로 길이 y
		int n = Integer.parseInt(br.readLine());  // 칼로 잘라야하는 점선의 개수

		// 가로로 자르는 위치와 세로로 자르는 위치를 각각 저장
		ArrayList<Integer> xCuts = new ArrayList<>(Arrays.asList(0, x)); // 세로로 자르기
		//ArrayList<Integer> xCuts = new ArrayList<>(List.of(0, x));
		ArrayList<Integer> yCuts = new ArrayList<>(Arrays.asList(0, y)); // 가로로 자르기
		//ArrayList<Integer> xCuts = new ArrayList<>(List.of(0, y));

		for (int i = 1; i <= n; i++) {
			st = new StringTokenizer(br.readLine());
			int dir = Integer.parseInt(st.nextToken()); // 가로: 0, 세로: 1
			int num = Integer.parseInt(st.nextToken()); // 점선 번호

			if (dir == 0) {        // 가로로 자르기
				yCuts.add(num);
			} else if (dir == 1) { // 새로로 자르기
				xCuts.add(num);
			}
		}
		Collections.sort(xCuts);
		Collections.sort(yCuts);

		int maxRow = 0;
		int maxCol = 0;

		for (int i = 1; i < xCuts.size(); i++) {
			int length = xCuts.get(i) - xCuts.get(i - 1);
			maxRow = Math.max(maxRow, length);
		}

		for (int i = 1; i < yCuts.size(); i++) {
			int length = yCuts.get(i) - yCuts.get(i - 1);
			maxCol = Math.max(maxCol, length);
		}
		System.out.println(maxRow * maxCol);

	}
}
