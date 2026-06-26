package Exception;

public class RTO {
	
	static void license(int age) throws RTOException
	{
		if(age>=18)
		{
			System.out.println("Elgible for license");
		}
		else
		{
			throw new RTOException("NOT ELIGIBLE");
		}
	}

	public static void main(String[] args) {
		try {
			license(16);
		}
		catch(RTOException e)
		{
			System.out.println(e.get());
		}

	}

}
class RTOException extends Exception
{
	private String msg;
	RTOException(String msg)
	{
		this.msg=msg;
	}
	public String get()
	{
		return msg;
	}
}
