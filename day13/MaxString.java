package day13;
/*UC 3: Given 3 Strings find

the maximum

- Ensure to test code with the Test
Case and repeat with the similar 3
Test cases in UC 1
- E.g. Apple Peach Banana
 * 
 * */

public class MaxString {
	
	public static String findMax(String n1,String n2,String n3) {
		String max=n1;
		if(n2.compareTo(max)>0) {
			max=n2;
		}
		if(n3.compareTo(max)>0) {
			max=n3;
		}
		
		return max;
	}
	
	public static void test(String n1,String n2,String n3,String n4) {
		String res=findMax(n1,n2,n3);
		
		if(res.equals(n4)) {
			System.out.println("Test Case Pass");
		}
		else {
			System.out.println("TestCase Failed");
		}
	}

	public static void main(String[] args) {
		//test1 first element max
		test("Peach","Apple", "Banana","Peach");
		
		//TEST2 2ND ELEMENT MAX	
		test("Apple","Peach","Banana","Peach");
		
		//test3 3rd element max
		test("Apple", "Banana","Peach","Peach");

	}

}
