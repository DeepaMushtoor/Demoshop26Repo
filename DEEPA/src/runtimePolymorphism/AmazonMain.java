package runtimePolymorphism;
class Amazon
{
	void order()
	{
		System.out.println("Order something");
	}
}

class AmazonNow extends Amazon
{
	void order()
	{
		System.out.println("10 mins delivery");
	}
}

class AmazonFresh extends Amazon
{
	void order()
	{
		System.out.println("Amazon grocery delivery");
	}
}

class AmazonPharma extends Amazon
{
	void order()
	{
		System.out.println("Amazon pharmacy delivery");
	}
}

class OnlineOrder
{
	static void buy(Amazon a)
	{
		a.order();
	}
}


public class AmazonMain {

	public static void main(String[] args) {

		AmazonNow an = new AmazonNow();
		AmazonFresh af = new AmazonFresh();
		AmazonPharma ap = new AmazonPharma();
		OnlineOrder.buy(ap);
		OnlineOrder.buy(af);
		OnlineOrder.buy(an);

	}

}
