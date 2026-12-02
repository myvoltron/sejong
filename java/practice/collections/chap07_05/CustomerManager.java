package chap07_05;

import java.util.*;

public class CustomerManager {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Integer> h = new HashMap<String, Integer>();
		Scanner sc = new Scanner(System.in);
		System.out.println("***마일리지 관리 프로그램입니다.***");
		while (true) {
			System.out.print("이름과 마일리지>>");
			String name = sc.next();
			if (name.equals("그만"))
				break;
			int points = sc.nextInt();
			
			if (h.get(name) != null) 
				points += h.get(name);
			h.put(name, points);
		}
		
		Set<String> keys = h.keySet();
		String max_name = "";
		int max_points = -1;
		for (String key: keys) {
			System.out.printf("(%s:%d)", key, h.get(key));
			if (h.get(key) > max_points) {
				max_points = h.get(key);
				max_name = key;
			}
		}
		
		System.out.println();
		System.out.println("가장 마일리지가 높은 고객은 " + max_name + "입니다.");
		System.out.println("프로그램을 종료합니다.");
	}

}
