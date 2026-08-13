abstract public class Animal {
    private String name;
    private AnimalType type;
    private int age;
    private HealthStatus healthStatus = HealthStatus.GOOD;

    public Animal(String name, AnimalType type, int age){
        this.name=name;
        this.type=type;
        if(age<0){
            this.age=0;
            throw new IllegalArgumentException("나이 음수 x");
            //System.out.println("나이는 음수일 수 없습니다 0으로 수정합니다.");

        }
        else{
            this.age=age;
        }


    }


    public void setAge(int age) {
        if(age<0){
            throw new IllegalArgumentException("나이 음수 x");
            /*System.out.println("나이는 -일 수 없습니다");
            return;*/
        }
        this.age = age;
    }

    public void setHealthStatus(HealthStatus healthStatus) {
        this.healthStatus = healthStatus;
    }

    public String getName() {
        return name;
    }

    public AnimalType getType() {
        return type;
    }

    public int getAge() {
        return age;
    }

    public HealthStatus getHealthStatus() {
        return healthStatus;
    }

    public void introduce(){
        System.out.print("저는 " + name + "입니다."
        + "종류는 " + type.getDisplayName() + "이고 나이는 " + age + "살입니다.");
        if(this.healthStatus==HealthStatus.QUARANTINE){
            System.out.println("격리중");
        }else {
            System.out.println();
        }
    }



    abstract public void  makeSount();

}
