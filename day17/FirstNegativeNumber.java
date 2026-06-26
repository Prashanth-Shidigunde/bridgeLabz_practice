package day17;

public class FirstNegativeNumber {
	public static int lenearSearch(int[] a) {
		for(int i=0;i<a.length;i++) {
			if(a[i]<0) {
				System.out.println(a[i]+" Found");
				return a[i];
			}
		}
		return -1;
	}
	public static String lenearSearch(String[] a,String b) {
		for(int i=0;i<a.length;i++) {
			if(a[i].equals(b)) {
				return "Found"+" at "+a[i];
			}
		}
		return "Not Found";
	}
	public static void main(String[] args) {
		int[] a= {1,2,-3,3,-1,4,5,6,-2,7,8,9};
		int i=lenearSearch(a);
		String s="my name is prashanth i am from banglore";
		String[] stringArray=s.split(" ");
		System.out.println(lenearSearch(stringArray,"banglore"));
		
	}
}
