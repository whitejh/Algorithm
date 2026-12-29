import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());

		ArrayList<Integer> list = new ArrayList<>();
		for (int i = 1; i <= N; i++)
			list.add(i);
		
		while (list.size() > 1) {
			ArrayList<Integer> newList = new ArrayList<>();
			for (int i = 1; i < list.size(); i += 2) {
				newList.add(list.get(i));
			}
			list = newList;
		}
		System.out.println(list.get(0));
	}
}

// 홀수 번째 칸의 수를 지우고
// 남은 숫자를 왼쪽으로 모으기

// list = nextList;는 데이터를 복사하는 코드가 아니라, list가 참조하는 ArrayList 객체를 변경하는 코드
// ArrayList의 마지막 인덱스 = list.size() - 1