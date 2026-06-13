package day18;

import java.util.ArrayList;
import java.util.Arrays;

public class SortEmployeesId {

	public static void main(String[] args) {
		Integer[] arr= {75, 90, 65, 82, 50};
		ArrayList<Integer> EmployeesId=new ArrayList<>(Arrays.asList(arr));
		System.out.println("Before Insertion sort");
		display(EmployeesId);
		insertionSort(EmployeesId);
		System.out.println("After Insertion sort");
		display(EmployeesId);
		EmployeesId.clear();


	}
	private static void insertionSort(ArrayList<Integer> employeesId) {
		int i,j,key;
		int n=employeesId.size();
		for(i=1;i<n;i++) {
			key=employeesId.get(i);
			j=i-1;
			while(j>=0 && employeesId.get(j)>key) {
				employeesId.set(j+1, employeesId.get(j));
				j=j-1;
			}
			employeesId.set(j+1, key);
		}
		
	}
	public static void display(ArrayList<Integer> EmployeesId) {
		for(Integer e:EmployeesId) {
			System.out.print(e+" ");
		}
		System.out.println();
		
	}
}
