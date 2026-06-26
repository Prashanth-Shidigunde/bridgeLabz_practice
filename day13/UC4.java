package day13;

public class UC4<T extends Comparable<T>> {

    T[] values;

    public UC4(T... values) {
    	this.values=values;
    }

    public T testMaximum() {
        return testMaximum(this.values);
    }

    public static <T extends Comparable<T>> T testMaximum(T[] values) {

        T max=values[0];
        for(int i=1;i<values.length;i++) {
        	if(values[i].compareTo(max)>0) {
        		max=values[i];
        	}
        }
        printMax(max);
        return max;
    }
    public static <T> void printMax(T max) {
    	System.out.println("Max Elements :"+max);
    }
    public static void main(String[] args) {

        UC4<Integer> intObj =new UC4<>(10, 40, 20,12,304,1);
        System.out.println("Maximum Integer = "+ intObj.testMaximum());
        UC4<Float> floatObj = new UC4<>(1.0f, 3.0f, 2.0f);
        System.out.println( "Maximum Float = "+ floatObj.testMaximum());
        UC4<String> strObj =new UC4<>("Apple","Peach","Banana");
        System.out.println("Maximum String = "+ strObj.testMaximum());
    }
}