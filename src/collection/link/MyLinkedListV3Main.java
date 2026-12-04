package collection.link;

public class MyLinkedListV3Main {

    public static void main(String[] args) {

        MyLinkedListV3<String> stringlist = new MyLinkedListV3<>();

        stringlist.add("a");
        stringlist.add("b");
        stringlist.add("c");
        String string = stringlist.get(0);
        System.out.println("string + " + string);

        MyLinkedListV3<Integer> intlist = new MyLinkedListV3<>();

        intlist.add(1);
        intlist.add(2);
        intlist.add(3);
        Integer integer = intlist.get(0);
        System.out.println("integer + " +integer);


    }
}
