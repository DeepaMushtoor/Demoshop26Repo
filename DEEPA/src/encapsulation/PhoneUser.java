package encapsulation;

public class PhoneUser {

	public static void main(String[] args) {
		Phone p = new Phone();
		System.out.println(p.getPhonePin());
		p.setPhonePin(3456);
		System.out.println(p.getPhonePin());

	}

}
