package day16;

public class QuickSort {
	public static void main(String[] args) {
		int[] a= {38,27,43,3,9,82,10};
		quickSort(a,0,a.length-1);
		for(int ar:a) {
			System.out.print(ar+" ");
		}
	}

	public static void quickSort(int[] a,int l,int h) {
		if(l<h) {
			int pivotIndex=pivot(a,l,h);
			quickSort(a,l,pivotIndex-1);
			quickSort(a, pivotIndex+1, h);
		}
	}
	public static int pivot(int[] a,int l,int h) {
		
		int pivot=a[h];
		int i=l-1;
		for(int j=l;j<h;j++) {
			
			if(a[j]<pivot) {
				i++;
				int temp=a[j];
				a[j]=a[i];
				a[i]=temp;
			}
		}
		int temp=a[i+1];
		a[i+1]=a[h];
		a[h]=temp;
		
		return i+1;
	}
}
