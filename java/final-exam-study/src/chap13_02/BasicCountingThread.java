package chap13_02;

import java.util.Scanner;

class MyThread extends Thread {
	int n = 1;
	
	public MyThread(String name) {
		super(name);
	}
	
	@Override
	public void run() {
		System.out.println("스레드 실행 시작");
		
		while (n <= 10) {
			System.out.print(n + " ");
			n += 1;
			try {
				sleep(500);
			} catch (InterruptedException e) {
				// TODO: handle exception
			}
		}
		System.out.println();
		System.out.println("스레드 종료");
	}
}

class MyThread2 implements Runnable {
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("스레드 실행 시작");
		for (int i = 1; i <= 10; i++) {
			System.out.print(i + " ");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO: handle exception
			}
		}
		System.out.println();
		System.out.println("스레드 종료");
	}
}

public class BasicCountingThread {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("main()을 실행합니다.");
		while (true) {
			System.out.print("시작하려면 go를 입력하세요>>");
			String st = sc.next();
			if (st.equals("go"))
				break;
		}
//		Thread th = new MyThread("카운팅 스레드");
		Thread th = new Thread(new MyThread2());
		th.setName("카운팅 스레드");
		th.start();

		try {
			th.join();
			System.out.println(th.getName() + " 종료");
		} catch (InterruptedException e) {
			// TODO: handle exception
		}

		System.out.println("main()을 종료합니다.");
	}
}
