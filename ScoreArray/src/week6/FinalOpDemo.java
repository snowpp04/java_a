package week6;

// 하나의 소스파일에 2개시앗으이 클래스가 정의될 경우
// 반드시 1개의 클래스만 접근제한자를 public 으로 지정할 수 있음
// 소스파일의 이름은 public 접근제한자를 가지는 클래스의 이름과 동일

class Good {}

class Better extends Good{
	//final : 오버라이딩 불가 메서드
	final protected void player() {}
}

final class Best extends Better {
	public void player() {}
}

public class FinalOpDemo {

	public static void main(String[] args) {
		
	}

}
