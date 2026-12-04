package collection.list;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class JavaListPerformanceTest {

    public static void main(String[] args) {

        int size = 50000;

        System.out.println("==ArrayList 추가 ==");
        addFirst(new ArrayList<>(), size  );
        addMid(new ArrayList<>(), size);

        ArrayList<Integer> arraylist = new ArrayList<>();
        addList(arraylist, size);

        System.out.println("==LinkedList 추가 ==");
        addFirst(new LinkedList<>(), size  );
        addMid(new LinkedList<>(), size);

        LinkedList<Integer> linkedlist = new LinkedList<>();
        addList(linkedlist, size);

        int loop = 10000;
        System.out.println("==ArrayList 조회 ==");
        getIndex(arraylist, loop , 0);
        getIndex(arraylist, loop , size/2);
        getIndex(arraylist, loop , size-1);

        System.out.println("==MyLinkList 조회 ==");
        getIndex(linkedlist, loop , 0);
        getIndex(linkedlist, loop , size/2);
        getIndex(linkedlist, loop , size-1);

        System.out.println("==ArrayList 검색 ==");
        search(arraylist,loop, 0);
        search(arraylist,loop, size/2);
        search(arraylist,loop, size-1);
        System.out.println("==MyLinkList 검색 ==");
        search(linkedlist,loop, 0);
        search(linkedlist,loop, size/2);
        search(linkedlist,loop, size-1);

    }

    private static void addFirst(List<Integer> list, int size) {
       long start = System.currentTimeMillis();
       for(int i = 0; i < size; i++) {
           list.add(0,i);
       }
       long end = System.currentTimeMillis();
        System.out.println("앞에 추가 - 크기 "+size+", 계산 시간" + (end-start)+"ms");
    }
    private static void addMid(List<Integer> list,int size) {
        long start = System.currentTimeMillis();
        for(int i = 0; i < size; i++) {
            list.add(i/2,i);
        }
        long end = System.currentTimeMillis();
        System.out.println("평군 추가 - 크기 "+size+", 계산 시간" + (end-start)+"ms");
    }
    private static void addList(List<Integer> list,int size) {
        long start = System.currentTimeMillis();
        for(int i = 0; i < size; i++) {
            list.add(i);
        }
        long end = System.currentTimeMillis();
        System.out.println("뒤에 추가 - 크기 "+size+", 계산 시간" + (end-start)+"ms");
    }

    private static void getIndex(List<Integer> list,int loop ,int index) {
        long start = System.currentTimeMillis();
        for(int i = 0; i<loop; i++){
            list.get(index);
        }
        long end = System.currentTimeMillis();
        System.out.println("index : "+ index+", 반복 : "+loop+", 계산 시간"+(end - start)+"ms");
    }

    private static void search(List<Integer> list,int loop ,int findValue) {
        long start = System.currentTimeMillis();
        for(int i = 0; i<loop; i++){
            list.indexOf(findValue);
        }
        long end = System.currentTimeMillis();
        System.out.println("findValue : " + findValue+", 반복 : " + loop +", 계산 시간: "+ (end - start) +"ms");
    }
}
