package step2;

import java.util.List;
import java.util.Scanner;

public class CommerceSystem {

    //속성
    private List<Product> products;


    //생성자
    public CommerceSystem(List<Product> products) {
        this.products = products;
    }

    //기능
    public void start() {
        System.out.println("[ 실시간 커머스 플랫폼 - 전자제품 ] ");
        Scanner sc = new Scanner(System.in);

        while (true) {
            for (int i = 0; i < products.size(); i++) {
                step2.Product p = products.get(i);

                System.out.printf("%d. %-15s | %,d원 | %s\n", i + 1, p.getItem(), p.getPrice(), p.getDescription());
            }
            System.out.println("0. 종료             | 프로그램 종료");
            System.out.println("번호를 입력해주세요. (0 입력시 종료)");
            int num = sc.nextInt();

            if (num == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                break;
            }


        }
    }
}
//Scanner 변경

//속생기 부분 표시
//들여쓰기 신경쓰기
