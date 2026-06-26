package day16;

public class MergeSort {
	public static void main(String[] args) {
		int[] a= {38,27,43,3,9,82,10};
		System.out.println("Before Sorting");
		for(int i:a) {
			System.out.print(i+" ");
		}
		System.out.println();
		System.out.println("After mergesort");
		mergeSort(a,0,a.length-1);
		for(int ar:a) {
			System.out.print(ar+" ");
		}
	}

	public static void mergeSort(int[] a,int l,int r) {
		if(l<r) {
			int mid=(l+r)/2;
			mergeSort(a,l,mid);
			mergeSort(a, mid+1, r);
			merge(a,l,mid,r);
		}
	}
	public static void merge(int[] a,int l,int mid,int r) {
		int n1=mid-l+1;
		int n2=r-mid;
		
		int[] leftArray=new int[n1];
		int[] rightArray=new int[n2];
		for(int i=0;i<n1;i++) {
			leftArray[i]=a[l+i];
		}
		for(int i=0;i<n2;i++) {
			rightArray[i]=a[mid+1+i];
		}
		int i=0,j=0,k=l;
		while(i<n1 && j<n2 ) {
			if(leftArray[i]>=rightArray[j]) {
				a[k]=rightArray[j];
				j++;
			}
			else {
				a[k]=leftArray[i];
				i++;
			}
			k++;
		}
		while(i<n1) {
			a[k++]=leftArray[i++];
		}
		while(j<n2) {
			a[k++]=rightArray[j++];
		}
	}
}
