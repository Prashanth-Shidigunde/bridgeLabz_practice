package day17;

public class FirstAndLastoccurence {
	public static int firstOccur(int[] ar,int k) {
		
		int l=0;
		int r=ar.length-1;
		int first=-1;
		while(l<=r) {
			int mid=l+(r-l)/2;
			if(ar[mid]==k) {
				first=mid;
				r=mid-1;
			}
			else if(ar[mid]<k) {
				l=mid+1;
			}
			else {
				r=mid-1;
			}
			System.out.println("mid=" + mid +
	                   " value=" + ar[mid]);
		}
		return first;
	}
	public static int lastOccur(int[] arr,int k) {
		int l=0;
		int r=arr.length-1;
		int last=-1;
		while(l<=r) {
			int mid=l+(r-l)/2;
			if(arr[mid]==k) {
				last=mid;
				l=mid+1;
			}
			else if(arr[mid]<k) {
				l=mid+1;
			}
			else {
				r=mid-1;
			}
			System.out.println("mid=" + mid +
	                   " value=" + arr[mid]);
		}
		return last;
	}

	public static void main(String[] args) {
		int[] arr = {1, 2, 2, 2, 3, 4, 4};
        int target = 4;
        
        System.out.println("First Occurence="+firstOccur(arr,target));
        System.out.println("Last occurence="+lastOccur(arr,target));

	}

}
