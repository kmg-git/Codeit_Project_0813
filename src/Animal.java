abstract public class Animal {
    private String name, species;
    private int age;

    public Animal(String name, String species, int age){
        this.name=name;
        this.species=species;
        if(age<0){
            this.age=0;
            System.out.println("나이는 음수일 수 없습니다 0으로 수정합니다.");
        }
        else{
            this.age=age;
        }


    }


    public void introduce(){
        System.out.println("저는 " + name + "입니다."
        + "종류는 " + species + "이고 나이는 " + age + "살입니다.");
    }

    public void setAge(int age) {
        if(age<0){
            System.out.println("나이는 -일 수 없습니다");
            return;
        }
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getAge() {
        return age;
    }

    abstract public void  makeSount();

}
