package day18;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SortBookOfPrice {
	public static void main(String[] args) {
		Integer[] ar={450, 299, 999, 150, 750, 399};
		ArrayList<Integer> bPrice=new ArrayList<Integer>(Arrays.asList(ar));
		System.out.println("Before Merge sort");
		display(bPrice);
		mergeSort(bPrice,0,bPrice.size()-1);
		System.out.println("After Merger Sort sort");
		display(bPrice);
		bPrice.clear();
		
	}
	
	private static void mergeSort(ArrayList<Integer> bPrice,int start,int end) {
		if(start<end) {
			int mid=start+(end-start)/2;
			mergeSort(bPrice,start,mid);
			mergeSort(bPrice,mid+1,end);
			merge(bPrice,start,mid,end);
		}
	}
	private static void merge(ArrayList<Integer> bPrice, int start, int mid, int end) {
		int n1=mid-start+1;
		int n2=end-mid;
		List<Integer> left=new ArrayList<Integer>(bPrice.subList(start, mid+1));
		List<Integer> right=new ArrayList<Integer>(bPrice.subList(mid+1, end+1));
		
		int i=0,j=0,k=start;
		while(i<n1 && j<n2) {
			if(left.get(i)>right.get(j)) {
				bPrice.set(k, right.get(j));
				j++;
			}
			else if(left.get(i)<right.get(j)) {
				bPrice.set(k, left.get(i));
				i++;
			}
			k++;
		}
		while(i<n1) {
			bPrice.set(k++, left.get(i++));
		}
		while(j<n2) {
			bPrice.set(k++, right.get(j++));
		}
	}
	public static void display(ArrayList<Integer> bPrice) {
		for(Integer bp:bPrice) {
			System.out.print(bp+" ");
		}
		System.out.println();
	}
}
