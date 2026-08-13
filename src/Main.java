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

        while(inputInt!=0)
        {
            System.out.println("===== 동물원 접수 =====\n" +
                    "1. 동물 등록\n" +
                    "2. 동물 정보 보기\n" +
                    "0. 종료");
            Scanner sc = new Scanner(System.in);
            inputInt = sc.nextInt();
            switch (inputInt){
                case 1 :
                    System.out.print("이름을 입력하세요 : ");
                    name = sc.next();

                    System.out.print("종을 입력하세요 : ");
                    species = sc.next();

                    System.out.print("나이를 입력하세요 : ");
                    age = sc.nextInt();
                    break;

                case 2 :
                    System.out.println("이름 : "+name);
                    System.out.println("종 : "+species);
                    System.out.println("나이 : "+age);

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