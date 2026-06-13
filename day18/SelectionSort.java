package day18;
import java.util.*;
public class SelectionSort {

	public static void main(String[] args) {
		//using bubble sort
		Integer[] arr= {75, 90, 65, 82, 50};
		ArrayList<Integer> studentMarks=new ArrayList<>(Arrays.asList(arr));
		System.out.println("Before Selection sort");
		display(studentMarks);
		SelectionSort(studentMarks);
		System.out.println("After Selection sort");
		display(studentMarks);
		studentMarks.clear();
		
	}
	
	private static void SelectionSort(ArrayList<Integer> studentMarks) {
		for(int i=0;i<studentMarks.size();i++) {
			int min=i;
			for(int j=i+1;j<studentMarks.size();j++) {
				if(studentMarks.get(min)>studentMarks.get(j)) {
					min=j;
				}
			}
			Integer temp=studentMarks.get(i);
			studentMarks.set(i, studentMarks.get(min));
			studentMarks.set(min, temp);
		}
		
	}

	public static void display(ArrayList<Integer> studentM) {
		for(Integer s:studentM) {
			System.out.print(s+" ");
		}
		System.out.println();
	}
}