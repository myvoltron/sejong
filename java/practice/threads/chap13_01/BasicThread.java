package chap13_01;

import java.util.Scanner;

class MyThread extends Thread {
	@Override
	public void run() {
		System.out.println("스레드 실행 시작");
		for (int i=1; i<=10; i++) {
			System.out.print(i + " ");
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
		for (int i=1; i<=10; i++) {
			System.out.print(i + " ");
		}
		System.out.println();
		System.out.println("스레드 종료");
	}
}

public class BasicThread {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("시작하려면 go를 입력하세요>>");
		String st = sc.next();
		if (st.equals("go")) {
//			Thread th = new MyThread();
			Thread th = new Thread(new MyThread2());
			th.start();
		}
	}
}
