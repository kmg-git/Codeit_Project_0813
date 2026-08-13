public class Animal {
    private String name, species;
    private int age;

    public Animal(String name, String species, int age){
        this.name=name;
        this.species=species;
        this.age=age;
    }


    public void introduce(){
        System.out.println("저는 " + name + "입니다."
        + "종류는 " + species + "이고 나이는 " + age + "살입니다.");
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

    public void  makeSount(){
        System.out.println("...");
    }

}
