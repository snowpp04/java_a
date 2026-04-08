package week6;

public class Cylinder extends Circle {
	private String color;

	public Cylinder(String color) {
		super();
		this.color = color;
	}
	
	public void findColor() {
		System.out.println(color + "공이다.");	
	}

	@Override
	public void findArea() {
		System.out.println("넚이는 2(π*반지름*반지름) + 2*(π*반지름*높이)이다.");
		//findRadius();
		//secret();
		// 오버라이딩한 서브클래스에서 슈퍼클래스의 오버라이딩된 메서드를 호출할 경우 super 연산자 사용
		// 서브클래스에서 기능을 추가할 경우 유용
		super.findArea(); // super << 부모 클래스꺼 가져다쓰기 
	}
	
	
}
 