package encapsulation;

public class GoogleUser {
	public static void main(String [] args)
	{
	Google g = new Google();
	System.out.println(g.getPwd());
	g.setPwd(4678);
	System.out.println(g.getPwd());
}
}
