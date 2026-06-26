package encapsulationpgm;

 class User
 {

	public static void main(String[] args)
	{
		Bank b=new Bank();
		System.out.println(b.getAtmpin());
		b.setAtmpin(3757);
		System.out.println(b.getAtmpin());
		

	}

}
