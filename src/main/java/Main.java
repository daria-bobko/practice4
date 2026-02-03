public class Main {
    public static void main(String[] args) {
        System.out.println("--------Task 1--------");

        Animal[] animals = {new Dog(), new Cat(), new Cat(), new Dog(), new Cat()};

        for (Animal animal : animals) {
            animal.speak();
        }

        System.out.println("--------Task 2--------");
        A a1 = new B();
        a1.process("hi");


        System.out.println("--------Task 3--------");
        Animal a2 = new Dog();
        Animal b = new Cat();

        if (a2 instanceof Dog){
            Dog dog = (Dog) a2;
            dog.fetchStick(); //Dog dog = (Dog) b -> ClassCastException
        }
        if (b instanceof Dog){
            Dog dog = (Dog) b;
            dog.fetchStick();
        }else {
            System.out.println("not a dog");
        }



    }

}

