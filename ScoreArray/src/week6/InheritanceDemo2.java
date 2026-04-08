package week6;

public class InheritanceDemo2 {

	public static void main(String[] args) {
		
		Circle c1 = new Circle();
		Cylinder c2 = new Cylinder("파란색");
		
		System.out.println("원 : ");
		c1.findRadius();
		c1.findArea();
		
		System.out.println("\n실린더 : ");
		c2.findRadius();
		c2.findColor();
		c2.findArea(); // << 오버라이딩된 메세드는 숨겨짐

	}

}
