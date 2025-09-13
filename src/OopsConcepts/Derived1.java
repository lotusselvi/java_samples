package OopsConcepts;

public class Derived1 extends Base1 {
	int b,tot;
	Derived1 (int a, int b)
	{
		super(a);//call the base class constructor
		System.out.println("Inside the derived contructor");
		this.b=b;
	}
	public void sum()
	{
		tot = a+b;
		System.out.println("Total="+tot);

	}
	@Override
	public void display() {
		System.out.println("Derived class display method");
	}
	public static void main(String[] args) 
	{
		Derived1 obj = new Derived1(3,4);
		obj.sum();
		obj.display();
		
	}

}
