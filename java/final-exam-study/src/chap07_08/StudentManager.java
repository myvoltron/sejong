package chap07_08;

import java.util.Scanner;

class Student {
	private String name;
	private String major;
	private int studentNumber;
	private double score;
	public boolean isScholarship = false; 
	
	public Student(String n, String m, int sn, double s) {
		name = n;
		major = m;
		studentNumber = sn;
		score = s;
		
		if (s > 4.0) {
			isScholarship = true;
		}
	}
	
	public void print() {
		System.out.printf("이름:%s\t전공:%s\t학번:%d\t학점평균:%.2f\n", name, major, studentNumber, score);
	}
	
	public String getName() {
		return name; 
	}
}

public class StudentManager {
	private static final int STUDENT_CNT = 4;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student [] students = new Student[STUDENT_CNT];
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("4명 이름, 전공, 학번, 학점 입력");
		for (int i=0; i<STUDENT_CNT; i++) {
			System.out.print(">>");
			String [] info = sc.nextLine().split(", ");
			students[i] = new Student(info[0], info[1], Integer.valueOf(info[2]), Double.valueOf(info[3]));
		}
		
		System.out.println("------------------------------");
		
		for (int i=0; i<STUDENT_CNT; i++) {
			students[i].print();
		}
		
		System.out.println("------------------------------");
		
		System.out.print("장학생: ");
		for (int i=0; i<STUDENT_CNT; i++) {
			if (students[i].isScholarship) {
				System.out.print(students[i].getName() + " ");
			}
		}
		System.out.println();
		
		System.out.println("------------------------------");
		
		while (true) {
			System.out.print("학생 이름 >>");
			String query = sc.next();
			if (query.equals("그만"))
				break; 
			
			boolean isFound = false; 
			for (int i=0; i<STUDENT_CNT; i++) {
				if (students[i].getName().equals(query)) {
					students[i].print();
					isFound = true;
					break;
				}
			}
			if (!isFound) {
				System.out.println(query + "학생이 없습니다.");
			}
		}
	}
}
