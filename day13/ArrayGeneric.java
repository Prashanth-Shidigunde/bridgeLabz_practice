package day13;

public class ArrayGeneric {
	public static <T> void data(T[] data) {
		for(T dat:data) {
			System.out.println(dat);
		}
	}
	

	public static void main(String[] args) {
		Integer[] a= {1,2,3,4,5};
		Double[] b= {1.0,2.0,3.0,4.0,5.0};
		data(a);
		data(b);
		
	}

}
