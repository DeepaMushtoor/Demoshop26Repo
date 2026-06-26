package logicAssignment;

public class LinearSearch {

	public static void main(String[] args) {
		int[] arr = {3,7,5,9,8,2};
		int key = 9;
		int i=0;
		while(i<arr.length)
		{
			if(arr[i]==key)
			{
				System.out.println(i);
				return;
			}
			i++;
		}
		System.out.println(-1);

	}

}
