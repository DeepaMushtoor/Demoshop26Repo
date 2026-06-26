package logicAssignment;

public class EvenInArray {

	public static void main(String[] args) {
		int [] arr = {3,4,5,6,7};
		int i=0;
		while(i<arr.length)
		{
			if(arr[i]%2==0)
				System.out.println(arr[i]);
			i++;
		}

	}

}
