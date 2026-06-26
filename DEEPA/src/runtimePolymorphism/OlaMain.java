package runtimePolymorphism;
class Vehicle
{
	void type()
	{
		System.out.println("Some Vehicle");
	}
}

class Auto extends Vehicle
{
	void type()
	{
		System.out.println("Auto ride");
	}
}

class Car extends Vehicle
{
	void type()
	{
		System.out.println("Car ride");
	}
}

class Bus extends Vehicle
{
	void type()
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
