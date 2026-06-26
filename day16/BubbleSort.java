package day16;

public class BubbleSort {
	public static void main(String[] args) {
		int[] a= {38,27,43,3,9,82,10};
		long start=System.currentTimeMillis();
		bubbleSort(a);
		long end=System.currentTimeMillis();
		for(int ar:a) {
			System.out.print(ar+" ");
		}
		System.out.println();
		System.out.println("Bubble Sort Time="+(end-start));
	}

	public static void bubbleSort(int[] a) {
		for(int i=0;i<a.length-1;i++) {
			for(int j=0;j<a.length-i-1;j++) {
				if(a[j]>=a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
	}
}
