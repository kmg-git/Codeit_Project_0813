public class Cat extends Animal{
    public Cat(String name, int age){
        super(name,"고양이", age);
    }

    @Override
    public void  makeSount(){
        System.out.println("야옹!");
    }
}
