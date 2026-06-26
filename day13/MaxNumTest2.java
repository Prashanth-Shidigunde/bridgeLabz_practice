package day13;
/*UC 2: Given 3 Floats

find the

maximum

- Ensure to test code with the Test Case and
 * 
 * */

public class MaxNumTest2 {
	
	public static Float findMax(Float n1,Float n2,Float n3) {
		Float max=n1;
		if(n2.compareTo(max)>0) {
			max=n2;
		}
		if(n3.compareTo(max)>0) {
			max=n3;
		}
		
		return max;
	}
	
	public static void test(Float n1,Float n2,Float n3,Float n4) {
		Float res=findMax(n1,n2,n3);
		
		if(res.equals(n4)) {
			System.out.println("Test Case Pass");
		}
		else {
			System.out.println("TestCase Failed");
		}
	}

	public static void main(String[] args) {
		//test1 first element max
		test(3.0f, 2.0f, 1.0f, 3.0f);
		
		//TEST2 2ND ELEMENT MAX	
		test(2.0f,3.0f,1.0f,3.0f);
		
		//test3 3rd element max
		test(1.0f,2.0f,3.0f,3.0f);

	}

}
