package collection.list.test.ex1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListEx2 {

    public static void main(String[] args) {
        System.out.println("n개의 정수를 입력하세요 (종료 0)");

        Scanner in = new Scanner(System.in);

        List<Integer> list = new ArrayList<Integer>();

        for (int i = 0; i < i+1; i++) {

            int num = in.nextInt();
            if( num != 0){
                list.add(num);

            }else{
                break;
            }

        }

        System.out.println("출력");

        for (int i = 0; i < list.size(); i++) {
            if(i != (list.size() -1)){

                System.out.print(list.get(i)+ ",");
            }else {

                System.out.println(list.get(i) );
            }
        }

    }
}
