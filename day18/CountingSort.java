package day18;

public class CountingSort {
	public static void main(String[] args) {
		int[] arr = {15, 12, 18, 10, 14, 13, 16};

	    System.out.println("Before Sorting:");

	    display(arr);

	    countingSort(arr);
	    	
	    System.out.println("After Ascending Counting Sort:");

	    display(arr);
		
	}
    
    private static void countingSort(int[] arr) {
		int max=arr[0];
		for(int n:arr) {
			if(max<n) {
				max=n;
			}
		}
		int count[]=new int[max+1];
		for(int n:arr) {
			count[n]++;
		}
		int index=0;
		for(int i=0;i<count.length;i++) {
			while(count[i]>0) {
				arr[index++]=i;
				count[i]--;
			}
		}
		
	}

	public static void display(int[] arr) {

        for(int num : arr) {

            System.out.print(num + " ");
        }

        System.out.println();
    }

}
