import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String line = br.readLine();
		char[] arr = line.toCharArray();
		int height = 10;

		for (int i = 0; i < arr.length - 1; i++) {
			if(arr[i] == '(') {
				if(arr[i+1] == '(') {
					height += 5;
				} else if(arr[i+1] == ')') {
					height += 10;
				}
			} else if(arr[i] == ')') {
				if(arr[i+1] == '(') {
					height += 10;
				} else if(arr[i+1] == ')') {
					height += 5;
				}
			}
		}
		System.out.println(height);
	}
}
