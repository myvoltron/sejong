package Num1;

import Util.*;

class PrintShop {
	private String pChar;  // 기본 출력 문자열
	private int maxNum = 3;   // 한줄당 최대 출력 갯수
	private int maxIter = 2;  // 최대 출력 "라인" 갯수
	
	PrintShop() {
		pChar = "#";
		maxNum = 3;
		maxIter = 2;
	}
	
	PrintShop(String pC) {
		pChar = pC;
		maxNum = 3;
		maxIter = 2;
	}
	
	PrintShop (String pC, int mN, int mI) {

	}
	

	void print() {

	}
	
	void printReverse() {

	}
	
}

public class JCE1 {
	public static void main(String[] args) {
		ReadText rT = new ReadText("num1");
		String line="";
		String tokens[];
		
		PrintShop p1;
		int i;
		
		//본인의 학번과 영어 이름을 출력!
		System.out.println("Student number and English name are here!");
		
		// DO NOT CHANGE THE CODES BELOW!
		// 아래의 코드는 절대로 수정하지 마세요!!!
		p1= new PrintShop();
		p1.print();
		p1.printReverse();
	
		while ((line = rT.readLine()) != null) {
			tokens = line.split(" ");
			p1 = new PrintShop(tokens[0],Integer.parseInt(tokens[1]),Integer.parseInt(tokens[2]));
			p1.print();
			p1.printReverse();

		}

		
	}

}