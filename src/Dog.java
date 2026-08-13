public class Dog extends Animal{
    public Dog(String name, int age){
        super(name,"개", age);
    }


    @Override
    public void  makeSount(){
        System.out.println("멍멍!");
    }
}
