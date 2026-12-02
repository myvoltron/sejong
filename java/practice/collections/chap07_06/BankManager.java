package chap07_06;

import java.util.*;

public class BankManager {
	HashMap<String, Integer> b = new HashMap<String, Integer>();
	
	public void deposit(String name, int v) {
		int value = v;
		if (b.get(name) != null) {
			value += b.get(name);
		}
		b.put(name, value);
	}
	
	public void withdraw(String name, int v) {
		if (b.get(name) != null) {
			int value = b.get(name);
			if (value - v < 0) {
				System.out.println("잔액이 부족하여 출금할 수 없음!!");
			} else {
				b.put(name, value - v);
			}
		}
	}
	
	public void show(String name) {
		if (!b.containsKey(name)) {
			System.out.println("등록되지 않은 이름!!");
		} else {
			System.out.printf("(%s:%s원)", name, b.get(name));
		}
	}
	
	public void showAll() {
		Set<String> keys = b.keySet();
		for (String key: keys) {
			show(key);
		}
	}
	
	public static void main(String[] args) {
		BankManager bankManager = new BankManager();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("***명품 은행에 오신 것을 환영합니다.***");
		int command;
		boolean is_quit = false;
		
		String name;
		int v; 
		while (true) {
			System.out.print("입금:1, 출금:2, 조회:3, 전체 조회:4, 종료:5>>");
			command = sc.nextInt();
			switch (command) {
			case 1:
				System.out.print("계좌명과 액수>>");
				bankManager.deposit(sc.next(), sc.nextInt());
				break;
			case 2:
				System.out.print("계좌명과 액수>>");
				bankManager.withdraw(sc.next(), sc.nextInt());
				break;
			case 3:
				System.out.print("계좌명>>");
				bankManager.show(sc.next());
				System.out.println();
				break;
			case 4:
				bankManager.showAll();
				System.out.println();
				break;
			case 5:
				is_quit = true;
				break;
			default:
				System.out.println("잘못된 입력!!");
				continue;
			}
			
			if (is_quit) {
				System.out.println("프로그램을 종료합니다.");
				break;
			}
		}
	}

}
