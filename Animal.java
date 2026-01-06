public class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
    void sleep(){
        System.out.println("Animal is sleeping");
    }
}
class cat extends Animal{
    void meow(){
        System.out.println("Cat says: Meow!");
    }

    public static void main(String[] args){
        cat c = new cat();
        c.eat();
        c.sleep();
        c.meow();

    }

}