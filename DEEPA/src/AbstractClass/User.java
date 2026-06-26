package AbstractClass;
interface Sample
{
	void add();
}
interface Demo
{
	void sub();
}
class Test implements Sample,Demo
{
	public void add()
	{
		System.out.println("HI");

	}
	public void sub()
	{
		System.out.println("HELLO");
	}
}

 class User {

	public static void main(String[] args) {
		Test t=new Test();
		t.add();
		t.sub();

	}

}
