package encapsulation;

public class NetBankingUser {

	public static void main(String[] args) {
		NetBanking n = new NetBanking();
		System.out.println(n.getNetBankingPassword());
		n.setNetBankingPassword("Bye@1432");
		System.out.println(n.getNetBankingPassword());

	}

}
