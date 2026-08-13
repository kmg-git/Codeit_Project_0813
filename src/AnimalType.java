public enum AnimalType {
    DOG("개"),
    CAT("고양이"),
    BIRD("새");

    private String korean;

    AnimalType(String korean){
        this.korean=korean;
    }

    public String getDisplayName(){
        return korean;
    }
}
