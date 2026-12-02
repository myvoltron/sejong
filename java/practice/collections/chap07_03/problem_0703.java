package chap07_03;

import java.util.*;

public class problem_0703 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Integer> h = new HashMap<String, Integer>();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("주식 종목과 주가를 입력하세요(예: 삼송전자 75000)");
		while (true) {
			System.out.print("종목, 주가>>");
			String [] argv = sc.nextLine().split(" ");
			if (argv[0].equals("그만"))
				break;
			
			h.put(argv[0], Integer.valueOf(argv[1]));
		}
		
		System.out.println("주가를 검색합니다.");
		while (true) {
			System.out.print("종목>>");
			String s = sc.next();
			
			if (s.equals("그만"))
				break;
			
			if (h.get(s) == null) {
				System.out.println(s + "은/는 없는 종목입니다.");
			} else {
				System.out.println(s + "의 주가는 " + h.get(s) + "원");
			}
		}
	}

}
