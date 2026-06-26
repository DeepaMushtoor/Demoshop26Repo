package myFamily5;
import java.util.ArrayList;

public class Sample {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.add(50);
		ArrayList b=new ArrayList();
		b.add(40);
		b.add(50);
		b.add(60);
		b.add(70);
		b.add(80);
	System.out.println(a);
	System.out.println(b);
	a.removeAll(b);
	System.out.println(a);
	System.out.println(b);
		
		
	}

}
