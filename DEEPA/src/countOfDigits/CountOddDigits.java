package countOfDigits;

 class CountOddDigits {

	public static void main(String[] args) {
		
		  int n=12345;
	        int count=0;
	        while(n!=0)
	        {
	          if(n%2==1)
	      	  count++;
	      	  n=n/10;
	        }
	        System.out.println(count);

	}

}
