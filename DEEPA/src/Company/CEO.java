package Company;

public class CEO {
	private void serverRoom()
	{
		System.out.println("Only he can access the server room");
	}
	
	void salesReport()
	{
		System.out.println("Only people within company can access sales report");
	}
	
	protected void bills()
	{
		System.out.println("Only people within the building can access");
	}
	
	public void deals()
	{
		System.out.println("everyone can see the deals made");
	}
}
