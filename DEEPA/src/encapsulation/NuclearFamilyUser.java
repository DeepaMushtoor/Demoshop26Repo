package encapsulation;

public class NuclearFamilyUser {

	public static void main(String[] args) {
		NuclearFamily n = new NuclearFamily();
		System.out.println(n.getPassword());
		n.setPassword(987654321);
		System.out.println(n.getPassword());

	}

}
