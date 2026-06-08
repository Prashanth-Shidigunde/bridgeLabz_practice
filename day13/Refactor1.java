/*
 * Refactor 1: Refactor all the 3 to
One Generic Method
and find the maximum

- Ensure the Generic Type extends
Comparable
 - Make the test case work

 * */

package day13;

public class Refactor1   {
	
	public static <T extends Comparable<T>> T  findMax(T n1,T n2,T n3) {
		T max=n1;
		if(n2.compareTo(max)>0) {
			max=n2;
		}
		if(n3.compareTo(max)>0) {
			max=n3;
		}
		
		return max;
	}
	
	public static <T extends Comparable<T>> void test(T n1,T n2,T n3,T n4) {
		T res=findMax(n1,n2,n3);
		
		if(res.equals(n4)) {
			System.out.println("Test Case Pass");
		}
		else {
			System.out.println("TestCase Failed");
		}
	}

	public static void main(String[] args) {
		
		//test1 first element max
				test(40, 30, 20, 40);
				
				//TEST2 2ND ELEMENT MAX	
				test(30,40,20,40);
				
				//test3 3rd element max
				test(20,30,40,40);
				
				//test1 first element max
				test(3.0f, 2.0f, 1.0f, 3.0f);
				
				//TEST2 2ND ELEMENT MAX	
				test(2.0f,3.0f,1.0f,3.0f);
				
				//test3 3rd element max
				test(1.0f,2.0f,3.0f,3.0f);
		//test1 first element max
				test("Peach","Apple", "Banana","Peach");
				
				//TEST2 2ND ELEMENT MAX	
				test("Apple","Peach","Banana","Peach");
				
				//test3 3rd element max
				test("Apple", "Banana","Peach","Peach");

	}

}
