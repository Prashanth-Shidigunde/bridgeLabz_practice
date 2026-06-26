package day18;
public class HeapSortAscending {

    public static void main(String[] args) {

        int[] arr = {45000, 30000, 60000, 25000, 50000};

        System.out.println("Before Sorting:");

        display(arr);

        heapSort(arr);

        System.out.println("After Ascending Heap Sort:");

        display(arr);
    }
    public static void heapSort(int[] arr) {
    	int n=arr.length;
    	for(int i=n/2-1;i>=0;i--) {
    		heapify(arr,n,i);
    	}
    	for(int i=n-1;i>=0;i--) {
    		int temp=arr[0];
    		arr[0]=arr[i];
    		arr[i]=temp;
    		heapify(arr,i,0);
    	}
    	
    }
    public static void heapify(int[] arr,int size,int root) {
    	int largest=root;
    	int left=root*2+1;
    	int right=root*2+2;
    	
    	if(left<size && arr[left]>arr[largest]) {
    		largest=left;
    	}
    	if(right<size && arr[right]>arr[largest]) {
    		largest=right;
    	}
    	if(largest!=root) {
    		int temp=arr[root];
    		arr[root]=arr[largest];	
    		arr[largest]=temp;
    		heapify(arr, size, largest);
    	}
    	
    }
    public static void display(int[] arr) {

        for(int num : arr) {

            System.out.print(num + " ");
        }

        System.out.println();
    }
}