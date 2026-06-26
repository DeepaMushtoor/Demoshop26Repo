package absraction;
interface Vehicle
{
	void type();
}

class Auto implements Vehicle
{
	public void type()
	{
		System.out.println("Auto ride");
	}
}

class Car implements Vehicle
{
	public void type()
	{
		System.out.println("Car ride");
	}
}

class Bus implements Vehicle
{
	public void type()
	{
		System.out.println("Bus ride");
	}
}

class Ola
{
	static void ride(Vehicle v)
	{
		v.type();
	}
}
public class OlaMain {

	public static void main(String[] args) {
		
		Auto a = new Auto();
		Bus b = new Bus();
		Car c = new Car();
		
		Ola.ride(c);
		Ola.ride(b);
		Ola.ride(a);
	}

}
