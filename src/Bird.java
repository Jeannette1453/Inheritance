public class Bird extends Animal {

    private String name;

    public Bird(String name){
        this.name=name;
    }

    public void fly(){
        System.out.println("Flying");
    }
    @Override
    public void makeSound(){
        System.out.println("Chirp");

    }
    public String getName() {
        return name;
    }
}