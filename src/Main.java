import java.util.Optional;
import java.util.Scanner;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        int inputInt=5;

        String name = " ";
        String species = " ";
        int age = 0;

        Animal[] zoo = new Animal[10];
        int zooCount=0;

        while(inputInt!=0)
        {
            System.out.println("===== 동물원 접수 =====\n" +
                    "1. 동물 등록\n" +
                    "2. 전체 동물 목록 보기\n" +
                    "0. 종료");
            Scanner sc = new Scanner(System.in);
            inputInt = sc.nextInt();
            switch (inputInt){
                case 1 :
                    if(zooCount==zoo.length){
                        System.out.println("배열이 가득 찼습니다");
                        break;
                    }
                    System.out.print("이름을 입력하세요 : ");
                    name = sc.next();

                    System.out.print("종을 입력하세요 : ");
                    species = sc.next();

                    System.out.print("나이를 입력하세요 : ");
                    age = sc.nextInt();
                    zoo[zooCount] = new Animal(name,species,age);
                    zooCount++;
                    break;

                case 2 :
                    for(int i = 0; i<zooCount; i++){
                        name=zoo[i].getName();
                        species=zoo[i].getSpecies();
                        age=zoo[i].getAge();

                        System.out.println("이름 : "+name);
                        System.out.println("종 : "+species);
                        System.out.println("나이 : "+age + "\n");

                    }



                    break;

                case 0 :
                    System.out.println("프로그램 종료");

                    break;

                default:
                    System.out.println("입력 오류");
                    break;
            }
        }

    }
}