package methodoverload;

class Animal {

	public void name() {
		System.out.println("Animal");
	}

}

class Cat extends Animal {

	public void name() {
		System.out.println("Cat");
	}

}

public class MethodOverRide {

	public static void main(String[] args) {

		Animal a = new Animal();
		Animal a1=new Cat();
		Cat c = new Cat();
		
		
		a.name();
		c.name();
		a1.name();
	}

}
