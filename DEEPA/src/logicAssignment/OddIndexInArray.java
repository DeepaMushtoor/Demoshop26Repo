package logicAssignment;

public class OddIndexInArray {

	public static void main(String[] args) {
		int [] arr = {3,4,5,6,7};
		int i=0;
		while(i<arr.length)
		{
			if(i%2==1)
				System.out.println(arr[i]);
			i++;
		}

	}

}
