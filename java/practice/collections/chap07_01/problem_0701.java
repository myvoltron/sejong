package chap07_01;

import java.util.*;

public class problem_0701 {
	public static void main(String[] args) {
		Vector<Integer> v = new Vector<Integer>();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("정수 입력(-1이면 입력 끝)>>");
		while (true) {
			int n = sc.nextInt();
			if (n == -1) {
				break;
			}
			
			v.add(n);
		}
		
		v.sort(null);
		System.out.println("제일 작은 수는 " + v.getFirst());
	}

}
