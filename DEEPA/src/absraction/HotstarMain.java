package absraction;
interface Content
{
	void view();
}

class Webseries implements Content
{
	public void view()
	{
		System.out.println("Webseries");
	}
}

class Movies implements Content
{
	public void view()
	{
		System.out.println("Movies");
	}
}

class LiveSports implements Content
{
	public void view()
	{
		System.out.println("Live sports");
	}
}

class Hotstar
{
	static void watch(Content c)
	{
		c.view();
	}
}
public class HotstarMain {

	public static void main(String[] args) {
		
		Webseries w = new Webseries();
		Movies m = new Movies();
		LiveSports l = new LiveSports();
		Hotstar.watch(l);
		Hotstar.watch(m);
		Hotstar.watch(w);
	}

}
