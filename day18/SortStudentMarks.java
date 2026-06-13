package day18;
import java.util.*;
public class SortStudentMarks {

	public static void main(String[] args) {
		//using bubble sort
		Integer[] arr= {75, 90, 65, 82, 50};
		ArrayList<Integer> studentMarks=new ArrayList<>(Arrays.asList(arr));
		System.out.println("Before Bubble sort");
		display(studentMarks);
		bubbleSort(studentMarks);
		System.out.println("After Bubble sort");
		display(studentMarks);
		studentMarks.clear();
		//insertion sort
		
	}
	private static void bubbleSort(ArrayList<Integer> studentMarks) {
		for(int i=0;i<studentMarks.size()-1;i++) {
			for(int j=0;j<studentMarks.size()-i-1;j++) {
				if(studentMarks.get(j)>=studentMarks.get(j+1)) {
					Integer temp=studentMarks.get(j);
					studentMarks.set(j, studentMarks.get(j+1));
					studentMarks.set(j+1, temp);
				}
			}
		}
		
	}
	public static void display(ArrayList<Integer> studentM) {
		for(Integer s:studentM) {
			System.out.print(s+" ");
		}
		System.out.println();
	}

}
