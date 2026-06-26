package day13;
/*UC 1: Given 3 Integers find
the maximum

- Ensure to test code with the Test Case.
- To ensure your Code works you need 3
test cases with Max Number at 1st, 2nd
and 3rd
- Use Integer Object and compareTo
 method to test the maximum number
 
 * 
 * */

public class MaxNumTest {
	
	public static Integer findMax(Integer n1,Integer n2,Integer n3) {
		int max=n1;
		if(n2.compareTo(max)>0) {
			max=n2;
		}
		if(n3.compareTo(max)>0) {
			max=n3;
		}
		
		return max;
	}
	
	public static void test(Integer n1,Integer n2,Integer n3,Integer n4) {
		Integer res=findMax(n1,n2,n3);
		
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

	}

}
