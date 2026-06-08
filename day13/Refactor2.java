package day13;

public class Refactor2<T extends Comparable<T>> {

    private T data1;
    private T data2;
    private T data3;

    public Refactor2(T data1, T data2, T data3) {
        this.data1 = data1;
        this.data2 = data2;
        this.data3 = data3;
    }

    public T testMaximum() {
        return testMaximum(data1, data2, data3);
    }

    public static <T extends Comparable<T>> T testMaximum(
            T n1, T n2, T n3) {

        T max = n1;

        if (n2.compareTo(max) > 0)
            max = n2;

        if (n3.compareTo(max) > 0)
            max = n3;

        return max;
    }

    public static void main(String[] args) {

        Refactor2<Integer> intObj =new Refactor2<>(10, 40, 20);
        System.out.println("Maximum Integer = "+ intObj.testMaximum());
        Refactor2<Float> floatObj = new Refactor2<>(1.0f, 3.0f, 2.0f);
        System.out.println( "Maximum Float = "+ floatObj.testMaximum());
        Refactor2<String> strObj =new Refactor2<>("Apple","Peach","Banana");
        System.out.println("Maximum String = "+ strObj.testMaximum());
    }
}