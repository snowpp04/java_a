/*
package week5;

import java.util.Scanner;

public class ScoreArray2 {
	
	// 멤버 변수
    private String[] subjects = {"Java", "C++",};
    private int[] scores = {90, 80};
    private Scanner sc;

    // 생성자
    public ScoreArray2() {
        sc = new Scanner(System.in);
    }

    // 점수 검색 로직
    public void searchScore() {
        System.out.print("검색할 과목 이름을 입력하세요 : ");
        String input = sc.next(); // input 값 받기

        int index = -1;
        for (int i = 0; i < subjects.length; i++) {
            if (subjects[i].equalsIgnoreCase(input)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println(subjects[index] + " 과목의 점수는 " + scores[index] + "점입니다.");
        } else {
            System.out.println("해당 과목을 찾을 수 없습니다.");
        }
        
    }

    public static void main(String[] args) {
        ScoreArray2 A = new ScoreArray2();
        A.searchScore();
    }
	

}
*/


