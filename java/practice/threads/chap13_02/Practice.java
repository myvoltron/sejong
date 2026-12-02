package chap13_02;

import java.util.Scanner;

class CountingThread extends Thread {
	private final int interval = 200;

	public CountingThread() {
		super("카운팅 스레드");
	}

	@Override
	public void run() {
		try {
			System.out.printf("%s 실행 시작. %.1f초 간격 출력\n", this.getName(), (double) interval / 1000);
			for (int i = 1; i <= 10; i++) {
				System.out.print(i + " ");
				sleep(interval);
			}
			System.out.println();
			System.out.println(this.getName() + " 종료");

		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}

public class Practice {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("main()을 실행합니다.");
		
		while (true) {
			System.out.print("시작하려면 go를 입력하세요>>");
			String input = sc.next();
			if (input.equals("go"))
				break;
		}
		
		CountingThread th = new CountingThread();
		th.start();
		
		try {
			th.join();
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		System.out.println("main()을 종료합니다.");
	}
}
