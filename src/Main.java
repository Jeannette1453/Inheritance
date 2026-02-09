
public class Main {
    public static void main(String[] args) {
        Animal animal =new Animal("Animal");
        Cat mycat =new Cat("Cat");
        Dog mydog =new Dog("Dog");
        Bird mybird=new Bird("Tweety");

        System.out.println("Animal says:");
        animal.makeSound();
        System.out.println("Cat says:");
        mycat.makeSound();
        System.out.println("Dog says:");
        mydog.makeSound();
        System.out.println("Bird says");
        mybird.makeSound();

        System.out.println("The whole animals");
        Animal animal1 = new Dog("Dog");
        Animal animal2 = new Cat("Cat");
        Animal animal3 = new Bird("Bird");

        animal1.makeSound();
        animal2.makeSound();
        animal3.makeSound();
        }


    }
