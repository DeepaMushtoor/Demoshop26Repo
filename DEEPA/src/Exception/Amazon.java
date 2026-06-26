package Exception;

public class Amazon {
	static void order(int amt) throws AmazonException
	{
		if(amt>=500)
		{
			System.out.println("FREE DELIVERY");
		}
		else
		{
			throw new AmazonException("DELIVERY CHARGES APPLIED");
		}
	}

	public static void main(String[] args) {
		try {
			order(300);
		}
		catch(AmazonException e)
		{
			System.out.println(e.get());
		}

	}

}
class AmazonException extends Exception
{
	private String msg;
	AmazonException(String msg)
	{
		this.msg=msg;
	}
	public String get()
	{
		return msg;
	}
}
 