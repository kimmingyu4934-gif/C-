package 김민규;

public class p280_AnonymousTest {
	public static void main(String[] args) {
		MyInterface inner = new MyInterface() {
			public void test() {
				System.out.println("테스트 입니다.");
			}
		};
		inner.test();
	}
}

interface MyInterface {
	public void test();
}

class MyClass implements MyInterface {
	public void test() {
		System.out.println("테스트 입니다.");
	}
}
