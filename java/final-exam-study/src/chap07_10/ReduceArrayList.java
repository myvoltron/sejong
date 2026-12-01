package chap07_10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class ReduceArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		ArrayList<String> words;
		
		while (true) {
			words = new ArrayList<String>();
			System.out.print("문자열들을 입력하세요>>");
			String [] strs = sc.nextLine().split(" ");
			if (strs[0].equals("그만"))
				break;
			
			for (String str: strs) {
				if (!words.contains(str))
					words.add(str);
			}
			
			for (String word: words) {
				System.out.print(word + " ");
			}
			System.out.println();
		}
	}
}
