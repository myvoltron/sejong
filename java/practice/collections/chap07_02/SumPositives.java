package chap07_02;

import java.util.*;

public class SumPositives {
	private Vector<Integer> v = new Vector<Integer>();
	private Scanner sc = new Scanner(System.in);
	
	public void read() {
		System.out.print("0이 입력될 때가지 정수 입력>>");
		while (true) {
			int value = sc.nextInt();
			if (value == 0)
				break;
			
			v.add(value);
		}
	}
	
	public void changeToZero() {
		for (int i=0; i<v.size(); i++) {
			if (v.get(i) < 0) {
				v.set(i, 0);
			}
		}
	}
	
	public void showAll() {
		for (int i=0; i<v.size(); i++) {
			System.out.print(v.get(i) + " ");
		}
		System.out.println();
	}
	
	public int add() {
		int result = 0;
		for (int i=0; i<v.size(); i++) {
			result += v.get(i);
		}
		return result;
 	}

	public static void main(String[] args) {
		SumPositives sp = new SumPositives();
		sp.read();
		sp.changeToZero();
		System.out.print("음수를 0으로 바꾸면 ");
		sp.showAll();
		System.out.println("양수들의 합은 " + sp.add());
	}

}
