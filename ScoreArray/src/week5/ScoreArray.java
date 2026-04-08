package week5;

import java.util.Scanner;

public class ScoreArray {
	
	private Scanner scanner = new Scanner(System.in);
	private String course[]; // 과목
	private int score[];	 // 점수
	
	private String courseArry[][];	// {과목 , 점수}
	
	private int flag;		// 사용되는 배열의 종류(1차원 , 2차원)
	private int arryLen; 	// 배열의 길이
	
	
	public ScoreArray(String[] course, int[] score) {
		this.course = course;
		this.score = score;
		flag = 0;
		arryLen = course.length;
	}
	
	public ScoreArray(String[][] courseArry) {
		this.courseArry = courseArry;
		flag = 1;
		arryLen = courseArry.length; // 행의 길이
	}
	
	// 배열의 특정 위치에 있는 과목명을 검색하고 점수를 반환
	// 특정 위치의 과목명이 검색할 과목명이 아닐 경우 -1 반환
	
	// pos : 비교할 과목명이 저장되어 있는 배열의 인덱스 번호
	// name : 검색(입력)할 과목명
	int scarchScore (int pos, String name) {
		
		if (flag == 0) {
			// toUpperCase() : 대문자로 변환
 			if (course[pos].toUpperCase().equals((name.toUpperCase()))){
				return this.score[pos];
			}
 		}
		else {
			if (courseArry[pos][0].toUpperCase().equals(name.toUpperCase())) {
				//Integer.parseInt : 문자열을 정수형으로 변환
				//Integer : 정수형 랩퍼클래스 , paresInt : 문자열을 정수형으로 변환
				return Integer.parseInt(courseArry[pos][1]);
			}
		}
		return -1;
	} 
	
	void scarchCourse() {
		while(true) {
			System.out.print("검색 과목>>");
			String name = scanner.next();
			if (name.equals("종료"))
				break;
			
			int i;
			for (i=0; i<arryLen; i++) {
				int ret = scarchScore (i, name);
				if (ret >=0 ) {
					System.out.println(name + "점수 : " + ret);
					break;
				}
			}
			if (i==arryLen) {
				System.out.println("검색된 과목이 없음!!!");
			}
		}
	}


}



