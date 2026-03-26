package step2;

import java.util.List;
import java.util.Scanner;

public class CommerceSystem {


    private List<Product> products;

    public CommerceSystem(List<Product> product) {
        this.products = products;
    }
        public void start() {
            Scanner sc = new Scanner(System.in);

            System.out.println("[ 실시간 커머스 플랫폼 - 전자제품 ] ");

            while (true) {
                for ( int i = 0;i < products.size();i++){step2.Product p = products.get(i);

                    System.out.printf("%d. %-15s | %,d원 | %s\n", i + 1, p.item, p.price, p.description);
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


