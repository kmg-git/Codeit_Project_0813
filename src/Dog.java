public class Dog extends Animal implements Feedable,Trainable{
    public Dog(String name, int age){
        super(name,AnimalType.DOG, age);
    }


    @Override
    public void  makeSount(){
        System.out.println("멍멍!");
    }

    @Override
    public void train() {
        System.out.println(getName() + "훈련을 시작합니다!. 앉아!");
    }

    @Override
    public void feed(String food) {
        System.out.println(getName() + "에게 먹이를 줍니다 : " + food);
    }
}
