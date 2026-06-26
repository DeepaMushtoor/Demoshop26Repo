package encapsulation;

public class OfficeEmployee {

	public static void main(String[] args) {
		Office o = new Office();
		System.out.println(o.getID());
		o.setID("My ID");
		System.out.println(o.getID());

	}

}
