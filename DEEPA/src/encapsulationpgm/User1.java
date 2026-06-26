package encapsulationpgm;

public class User1 {

	public static void main(String[] args) {
	Instagram i=new Instagram();
	String x=i.getPwd();
			System.out.println(x);
	i.setPwd("punga@1432");
		System.out.println(i.getPwd());	

	}

}
