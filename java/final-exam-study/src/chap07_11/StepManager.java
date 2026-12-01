package chap07_11;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;

public class StepManager {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, ArrayList<Integer>> stepHashMap = new HashMap<String, ArrayList<Integer>>();
		
		Scanner sc = new Scanner(System.in);
		
		while (true) {
			System.out.print("이름과 걸음수>>");
			String [] line = sc.nextLine().split(" ");
			if (line[0].equals("그만"))
				break; 
			
			if (stepHashMap.containsKey(line[0])) {
				ArrayList<Integer> steps = stepHashMap.get(line[0]);
				for (int i=1; i<line.length; i++) {
					steps.add(Integer.valueOf(line[i]));
				}
			} else {
				ArrayList<Integer> steps = new ArrayList<Integer>();
				for (int i=1; i<line.length; i++) {
					steps.add(Integer.valueOf(line[i]));
				}
				stepHashMap.put(line[0], steps);	
			}
		}
		
		Set<String> keys = stepHashMap.keySet();
		String maxName = "";
		int maxSteps = -1;
		for (String key: keys) {
			ArrayList<Integer> steps = stepHashMap.get(key);
			int sum = 0;
			for (int n: steps) {
				sum += n; 
			}
			
			if (maxSteps < sum) {
				maxSteps = sum;
				maxName = key;
			}
		}
		
		System.out.println("걸음수가 가장 많은 사람은 " + maxName + " " + maxSteps + "보");
		
		while (true) {
			System.out.print("검색할 이름>>");
			String search = sc.next();
			if (search.equals("그만"))
				break;
			
			if (!stepHashMap.containsKey(search)) {
				System.out.println(search + "은/는 없는 학생입니다.");
				continue; 
			}
			
			int avg = 0;
			for (int step: stepHashMap.get(search)) {
				avg += step;
				System.out.print(step + " ");
			}
			avg /= stepHashMap.get(search).size();
			System.out.println("평균 " + avg);
		}
	}

}
