package runtimePolymorphism;
class Event
{
	void content()
	{
		System.out.println("Some content");
	}
}

class ComedyShow extends Event
{
	void content()
	{
		System.out.println("Comedy show");
	}
}

class Movie extends Event
{
	void content()
	{
		System.out.println("Movies");
	}
}

class IPL extends Event
{
	void content()
	{
		System.out.println("IPL Matches");
	}
}

class BookMyShow
{
	static void book(Event e)
	{
		e.content();
	}
}

public class BookMyShowMain {

	public static void main(String[] args) {
	
		ComedyShow c = new ComedyShow();
		Movie m = new Movie();
		IPL i = new IPL();
		BookMyShow.book(c);
		BookMyShow.book(m);
		BookMyShow.book(i);
		
	}

}
