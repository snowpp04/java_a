package week5;

public class ScoreArrayEx {

	public static void main(String[] args) {
		String course [] = { "JAVA", "C++", "HTML5", "컴퓨터비젼", "프로젝트" };
		int score [] = {95,88,76,62,55};
		
		String courseArry[][] = {
				{"JAVA", "95"},
				{"C++", "88"},
				{"HTML5", "76"},
				{"컴퓨터비젼", "62"},
				{"프로젝트", "55"},
				
		};
		
		ScoreArray obj = new ScoreArray(courseArry);
		obj.scarchCourse();
		System.out.println("프로그램 종료!!");
	}
}
