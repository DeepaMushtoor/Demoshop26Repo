package myFamily5;

import java.util.ArrayList;

public class Sample1 {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(10);
		a.add(20);
		a.add(56.7);
		a.add('A');
		a.add(true);
		a.add(null);
		a.add(20);
for(int i=0;i<a.size();i++)
{
	System.out.println(a.get(i));
}
	}

}
