import java.util.*;
import java.util.stream.Collectors;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        int inputInt=5;
        String inputString =" ";
        String name = " ";
        String species = " ";
        int age = 0;
        //Animal animal;
        String keeperName=" ";


        ArrayList<Animal> zoo = new ArrayList<>();
        Set<String> nameSet = new HashSet<>();
        Map<String, List<Animal>> keeperToAnimals = new HashMap<>();
        Map<String, List<Integer>> keeperGroups = new HashMap<>();


        while(inputInt!=0)
        {
            try{
                System.out.println("===== 동물원 접수 =====\n" +
                        "1. 동물 등록\n" +
                        "2. 전체 동물 목록 보기\n" +
                        "3. 훈련 가능한 동물 훈련시키기\n" +
                        "4. 먹이주기\n"+
                        "5. 동물 건강상태 변경\n" +
                        "6. 사육사별 담당 동물 보기\n"+
                        "7. 사육사별 전체 현황 보기\n"+
                        "0. 종료");
                Scanner sc = new Scanner(System.in);
                inputInt = sc.nextInt();
                switch (inputInt){
                    case 1 :
                        /*if(zooCount==zoo.length){
                            System.out.println("배열이 가득 찼습니다");
                            break;
                        }*/
                        System.out.println("1. 개  2. 고양이  3. 새");
                        inputInt = sc.nextInt();

                        System.out.print("이름을 입력하세요 : ");
                        name = sc.next();

                        if(nameSet.contains(name)){
                            throw new IllegalStateException("중복된 이름");
                        }
                        else{
                            nameSet.add(name);
                        }

                        /*for(Animal animal : zoo){
                            if(animal.getName().equals(name)){
                                throw new IllegalStateException("중복된 이름");
                            }
                        }*/

                        System.out.print("나이를 입력하세요 : ");
                        age = sc.nextInt();

                        switch (inputInt){
                            case 1 :
                                zoo.add(new Dog(name,age));
                                break;
                            case 2:
                                zoo.add(new Cat(name,age));
                                break;
                            case 3:
                                zoo.add(new Bird(name,age));
                                break;
                        }
                        System.out.println("담당 사육사를 입력하세요 : ");
                        keeperName = sc.next();

                        keeperToAnimals.computeIfAbsent(keeperName, key -> new ArrayList<>()).add(zoo.get(zoo.size()-1));

                        break;//////////////////////////////////////////////////////1번

                    case 2 :
                        for(Animal animal : zoo){
                            animal.introduce();//stage2에서 했어야 했지만 누락되서 3에서 작업
                            animal.makeSount();

                        }
                        break;

                    case 3:
                        for(Animal animal : zoo){
                            if(animal instanceof Trainable){
                                ((Trainable) animal).train();
                            }
                        }
                        break;
                    case 4:
                        for(Animal animal : zoo){
                            if(animal instanceof Feedable){
                                System.out.println(animal.getName()+"에게 줄 사료 : ");
                                ((Feedable) animal).feed(sc.next());
                            }
                        }

                        break;
                    case 5:
                        System.out.println("변경할 동물의 이름을 입력하세요 : ");
                        inputString=sc.next();
                        for(Animal animal : zoo){
                            if(animal.getName().equals(inputString)){
                                System.out.println("기분은 아래 목록이 있습니다.");
                                for(HealthStatus healthStatus : HealthStatus.values()){
                                    System.out.println(healthStatus);
                                }
                                System.out.println("변경할 기분은 : ");
                                inputString = sc.next();

                                animal.setHealthStatus(HealthStatus.valueOf(inputString));
                            }
                        }

                        break;
                    case 6:
                        System.out.println("사육사 이름을 입력하세요 : ");
                        keeperName = sc.next();
                        //System.out.println(keeperToAnimals.get(keeperName));
                        for(Animal animal : keeperToAnimals.get(keeperName)){
                            animal.introduce();
                        }
                    case 7:
                        for (Map.Entry<String, List<Animal>> entry : keeperToAnimals.entrySet()) {

                            String keeper = entry.getKey();
                            List<Animal> animals = entry.getValue();

                            int dogCount = 0;
                            int catCount = 0;
                            int birdCount = 0;

                            for (Animal animal : animals) {
                                switch (animal.getType()) {
                                    case DOG:
                                        dogCount++;
                                        break;
                                    case CAT:
                                        catCount++;
                                        break;
                                    case BIRD:
                                        birdCount++;
                                        break;
                                }
                            }

                            keeperGroups.put(
                                    keeper,
                                    List.of(dogCount, catCount, birdCount)
                            );
                        }
                        System.out.println("개,고양이,새 순서로 담당 마릿수");
                        System.out.println(keeperGroups);

                        //끄아악
                        break;

                    case 0 :
                        System.out.println("프로그램 종료");


                        break;

                    default:
                        System.out.println("입력 오류");
                        break;
                }

            }catch (InputMismatchException e ){
                System.out.println("숫자를 입력해 주세요");
            }catch (IllegalArgumentException | IllegalStateException e){
                System.out.println(e.getMessage());
            }
            finally {
                System.out.println("\n메뉴 시작점으로 돌아갑니다.\n");
            }

        }

    }
}