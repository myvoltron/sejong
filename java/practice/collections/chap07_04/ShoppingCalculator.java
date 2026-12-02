package chap07_04;

import java.util.*;

public class ShoppingCalculator {
	private HashMap<String, Integer> h = new HashMap<String, Integer>();
	
	public void init() {
		h.put("고추장", 3000);
		h.put("만두", 500);
		h.put("새우깡", 1500);
		h.put("콜라", 600);
		h.put("참치캔", 2000);
		h.put("치약", 1800);
		h.put("연어", 2500);
		h.put("삼겹살", 2500);
	}
	
	public int search(String s) {
		if (h.get(s) != null) {
			return h.get(s);
		}
		return -1;
	}
	
	public void showAll() {
		Set<String> keys = h.keySet();
		
		for (String key: keys) {
			System.out.printf("[%s,%s] ", key, h.get(key));
		}
		System.out.println();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ShoppingCalculator cal = new ShoppingCalculator();
		cal.init();
		Scanner sc = new Scanner(System.in);
		System.out.println("쇼핑 비용을 계산해드립니다. 구입 가능 물건과 가격은 다음과 같습니다.");
		cal.showAll();
		while (true) {
			int result = 0;
			System.out.print("물건과 개수를 입력하세요>>");
			String [] argv = sc.nextLine().split(" ");
			if (argv.length % 2 != 0) {
				if (argv[0].equals("그만"))
					break;
				
				System.out.println("입력에 문제가 있습니다!");
				continue;
			}
			boolean is_wrong = false; 
			for (int i=0; i<argv.length; i+=2) {
				int price = cal.search(argv[i]);
				if (price < 0) {
					System.out.println(argv[i] + "은/는 없는 상품입니다!");
					is_wrong = true;
					break;
				}
				int count = Integer.valueOf(argv[i + 1]);
				
				result += price * count;
			}
			if (is_wrong) 
				continue;
			System.out.println("전체 비용은 " + result + "원입니다.");
		}
		
	}

}
