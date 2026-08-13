public class Bird extends Animal{
    public Bird(String name, int age){
        super(name,"새", age);
    }

    @Override
    public void  makeSount(){
        System.out.println("짹쨱!");
    }
}
