package OopsConcepts;

public class OverloadingDemo {
	void display() {
	System.out.println("Hello!..");
	}
	void display(String name) {
		System.out.println("Hello " + name);
	}
	void display(int a,int b) {
		System.out.println("Product = " +a*b);
	}
	public static void main(String[] args) {
		OverloadingDemo obj1 = new OverloadingDemo();
		obj1.display();
		obj1.display("Thamarai");
		obj1.display(2,6);
	}
}
