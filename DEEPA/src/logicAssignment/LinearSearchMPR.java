package logicAssignment;

public class LinearSearchMPR {
	static int search(int[] arr, int key)
	{
		int i=0;
		while(i<arr.length)
		{
			if(arr[i]==key)
			{
				System.out.println(i);
				return i;
			}
			i++;
		}
		return -1;
	}
	
	public static void main(String[] args) 
	{
		int[] arr = {3,7,5,9,8,2};
		int key = 9;
		int x = search(arr,key);
		System.out.println((x==3)?"Test pass":"Test fail");
	}
}
