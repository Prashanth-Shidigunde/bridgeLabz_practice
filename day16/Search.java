package day16;

public class Search {
	
	public static int lenearSearch(int[] a,int key) {
		for(int i=0;i<a.length;i++) {
			if(key==a[i]) {
				System.out.println("Found");
				return i;
			}
		}
		return -1;
	}
	public static int binarySearch(int[] a,int key) {
		int l=0,h=a.length-1;
		while(l<=h) {
			int mid=(l+h)/2;
			if(a[mid]==key) {System.out.println("Found"); return mid;}	
			else if(a[mid]<key) l=mid+1;
			else h=mid-1;
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,6,7,8,9};
		int i=lenearSearch(a,6);
		System.out.println(i);
		System.out.println(System.nanoTime());
		i=binarySearch(a,6);//lenearSearch(a,6);
		System.out.println(i);
		System.out.println(System.nanoTime());
		

	}

}
