package runtimePolymorphism;
class Food
{
	void orderFood()
	{
		System.out.println("Some food");
	}
}

class Meghanas extends Food
{
	void orderFood()
	{
		System.out.println("Biryani");
	}
}

class Dominos extends Food
{
	void orderFood()
	{
		System.out.println("Pizza");
	}
}

class McDonalds extends Food
{
	void orderFood()
	{
		System.out.println("Burger");
	}
}

class Swiggy
{
	static void buy(Food f)
	{
		f.orderFood();
	}
}


public class FoodMain {

	public static void main(String[] args) {
		Meghanas b= new Meghanas();
		Dominos d = new Dominos();
		McDonalds m = new McDonalds();
		Swiggy.buy(m);
		Swiggy.buy(b);
		Swiggy.buy(d);

	}

}
