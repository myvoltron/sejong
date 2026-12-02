package myownproject;

import java.util.Calendar;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.StringTokenizer;

class Dictionary {
	private static String[] kor = { "사랑", "아기", "돈", "미래", "희망" };
	private static String[] eng = { "love", "baby", "money", "future", "hope" };

	public static String kor2Eng(String word) {
		for (int i = 0; i < kor.length; i++) {
			if (word.equals(kor[i])) {
				return eng[i];
			}
		}
		return null;
	}
}

public class practice {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String word;
		while (true) {
			System.out.print("한글 단어>>");
			word = scanner.next();

			if (word.equals("stop")) {
				break;
			}

			String result = Dictionary.kor2Eng(word);
			if (result != null) {
				System.out.printf("%s는 %s\n", word, result);
			} else {
				System.out.printf("%s는 없음\n", word);
			}

		}

		scanner.close();
	}
}