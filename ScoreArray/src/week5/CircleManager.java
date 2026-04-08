package week5;

import java.util.Scanner;

class Circle {
    private double radius;
    private double result;

    public Circle(double radius) {
        this.radius = radius;
    }
    public void show(int pos) {
    	System.out.println("결과 (" + pos + ") :" + result);
    }
    public double getArea() {
    	result = Math.PI*radius; // 이 애매한 수식은 뭘까 넓이도 둘레도 반지름 비교도 아닌 쓸데없는 ,,, 
        return result;
    }
}


public class CircleManager {
	Scanner scanner = new Scanner(System.in);
	
	// Circle 차입 배열을 생성 후 반환 
	Circle[] createCircle(int num) {
		Circle c[] = new Circle [num];
		for(int i = 0; i<num; i++) {
			System.out.print("radius(정수) >>");
			double radius = scanner.nextDouble();
			c[i] = new Circle(radius);
		}
		return c;
	}
	// 가장 큰 면적을 가지는 Circle 객체가 저장된 인덱스를 반환
	int biggestIndex (Circle c []) {
		int biggest = 0;
		for(int i = 1; i < c.length; i++) {
			if(c[biggest].getArea() < c[i].getArea())
				biggest = i;
		}
		return biggest;
	}
	
	
    public static void main(String[] args) {
    	// 같은 클래스내에 정의된 메서드라도 정적 메서드에서는 인스턴스 메서드를 직접 호출할 수 없음
    	// 반드시 객체로 생성한 후에 인서턴스 메서드를 호출
    	CircleManager cm = new CircleManager();
    	Circle[] arry = cm.createCircle(3);
    	
    	System.out.print("면적이 가장 큰 원");
    	int pos = cm.biggestIndex(arry);
    	arry[pos].show(pos);
    }
    
	
	
    }