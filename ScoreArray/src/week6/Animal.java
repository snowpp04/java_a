package week6;

public class Animal {
	
	public Animal(String s) {
		// 자바에서 모든 클래스는 최상위 슈퍼클래스인 Object 클래스를 상속받아서 생성됨.
		// 상속관계가 없는 일반 클래스에서 super() 사용은 최상위 클래스인 Object 클래스의 생성자 호출을 의미
		super();
		System.out.println("동물 : "  + s);
	}

}
