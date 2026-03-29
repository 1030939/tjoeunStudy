package _06_constructor;

class ConOver {
	int num;
	double dou;
	String name;
	
	ConOver() {
		System.out.println("매개변수가 없는 생성자");
		num = 1;
		dou = 1.0;
		name = "홍길동";
	}
	
	ConOver(int num) {
		System.out.println("매개변수가 1개(int)인 생성자");
		this.num = num;
		dou = 1.0;
		name = "홍길동";
	}
	
	ConOver(String name) {
		System.out.println("매개변수가 1개(String)인 생성자");
		num = 1;
		dou = 1.0;
		this.name = name;
	}
	
	ConOver(int num, double dou) {
		System.out.println("매개변수가 2개인 생성자");
		this.num = num;
		this.dou = dou;
		name = "홍길동";
	}
	
	ConOver(int num, double dou, String name) {
		System.out.println("매개변수가 3개인 생성자");
		this.num = num;
		this.dou = dou;
		this.name = name;
	}
	
	void info() {
		System.out.println("int : " + num);
		System.out.println("double : " + dou);
		System.out.println("name : " + name);
	}
}

public class ConOverloadingRun {

	public static void main(String[] args) {
		ConOver co = new ConOver();
		co.info();
		System.out.println("----------------------");
		
		co = new ConOver(10);
		co.info();
		System.out.println("----------------------");
		
		co = new ConOver("더조은");
		co.info();
		System.out.println("----------------------");
		
		co = new ConOver(100, 3.14);
		co.info();
		System.out.println("----------------------");
		
		co = new ConOver(7, 1.23, "tjoeun");
		co.info();
		System.out.println("----------------------");
	}

}
