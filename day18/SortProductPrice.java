package day18;

import java.util.*;

public class SortProductPrice {

	public static void main(String[] args) {
		Integer[] ar={450, 299, 999, 150, 750, 399};
		ArrayList<Integer> pPrice=new ArrayList<Integer>(Arrays.asList(ar));
		System.out.println("Before Merge sort");
		display(pPrice);
		quickSort(pPrice,0,pPrice.size()-1);
		System.out.println("After Merger Sort sort");
		display(pPrice);
		pPrice.clear();

	}
	private static void quickSort(ArrayList<Integer> pPrice, int l, int h) {
		if(l<h) {
			int pivotIndex=pivot(pPrice,l,h);
			quickSort(pPrice, l, pivotIndex-1);
			quickSort(pPrice, pivotIndex+1, h);
		}
		
	}
	private static int pivot(ArrayList<Integer> pPrice,int l, int h) {
		int pi=pPrice.get(h);
		int i=l-1;
		for(int j=l;j<h;j++) {
			if(pi>pPrice.get(j)) {
				i++;
				Integer temp=pPrice.get(j);
				pPrice.set(j, pPrice.get(i));
				pPrice.set(i, temp);
			}
		}
		Integer temp=pPrice.get(i+1);
		pPrice.set(i+1, pi);
		pPrice.set(h, temp);
		return i+1;
	}
	public static void display(ArrayList<Integer> pPrice) {
		for(Integer pp:pPrice) {
			System.out.print(pp+" ");
		}
		System.out.println();
	}

}
