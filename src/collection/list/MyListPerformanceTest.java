package collection.list;



public class MyListPerformanceTest {

    public static void main(String[] args) {

        int size = 50000;

        System.out.println("==MyArrayList 추가 ==");
        addFirst(new MyArrayList<>(), size  );
        addMid(new MyArrayList<>(), size);

        MyArrayList<Integer> arraylist = new MyArrayList<>();
        addList(arraylist, size);

        System.out.println("==MyLinkedList 추가 ==");
        addFirst(new MyLinkedList<>(), size  );
        addMid(new MyLinkedList<>(), size);

        MyLinkedList<Integer> linkedlist = new MyLinkedList<>();
        addList(linkedlist, size);

        int loop = 10000;
        System.out.println("==MyArrayList 조회 ==");
        getIndex(arraylist, loop , 0);
        getIndex(arraylist, loop , size/2);
        getIndex(arraylist, loop , size-1);

        System.out.println("==MyLinkList 조회 ==");
        getIndex(linkedlist, loop , 0);
        getIndex(linkedlist, loop , size/2);
        getIndex(linkedlist, loop , size-1);

        System.out.println("==MyArrayList 검색 ==");
        search(arraylist,loop, 0);
        search(arraylist,loop, size/2);
        search(arraylist,loop, size-1);
        System.out.println("==MyLinkList 검색 ==");
        search(linkedlist,loop, 0);
        search(linkedlist,loop, size/2);
        search(linkedlist,loop, size-1);

    }

    private static void addFirst(MyList<Integer> list,int size) {
       long start = System.currentTimeMillis();
       for(int i = 0; i < size; i++) {
           list.add(0,i);
       }
       long end = System.currentTimeMillis();
        System.out.println("앞에 추가 - 크기 "+size+", 계산 시간" + (end-start)+"ms");
    }
    private static void addMid(MyList<Integer> list,int size) {
        long start = System.currentTimeMillis();
        for(int i = 0; i < size; i++) {
            list.add(i/2,i);
        }
        long end = System.currentTimeMillis();
        System.out.println("평군 추가 - 크기 "+size+", 계산 시간" + (end-start)+"ms");
    }
    private static void addList(MyList<Integer> list,int size) {
        long start = System.currentTimeMillis();
        for(int i = 0; i < size; i++) {
            list.add(i);
        }
        long end = System.currentTimeMillis();
        System.out.println("뒤에 추가 - 크기 "+size+", 계산 시간" + (end-start)+"ms");
    }

    private static void getIndex(MyList<Integer> list,int loop ,int index) {
        long start = System.currentTimeMillis();
        for(int i = 0; i<loop; i++){
            list.get(index);
        }
        long end = System.currentTimeMillis();
        System.out.println("index : "+ index+", 반복 : "+loop+", 계산 시간"+(end - start)+"ms");
    }

    private static void search(MyList<Integer> list,int loop ,int findValue) {
        long start = System.currentTimeMillis();
        for(int i = 0; i<loop; i++){
            list.indexOf(findValue);
        }
        long end = System.currentTimeMillis();
        System.out.println("findValue : " + findValue+", 반복 : " + loop +", 계산 시간: "+ (end - start) +"ms");
    }
}
