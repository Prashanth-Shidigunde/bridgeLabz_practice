package day16;
import java.util.*;

public class CollectionSearch {

	public static void main(String[] args) {
		Integer[] ar={1,2,3,4,5,5,6,7};
		ArrayList<Integer> a=new ArrayList<>(Arrays.asList(ar));
		long start=System.currentTimeMillis();
		System.out.println(a.contains(5));
		long end=System.currentTimeMillis();
		System.out.println("ArrayList Search Time = "+(end-start));
		HashSet<Integer> b=new HashSet<>(Arrays.asList(ar));
		start=System.currentTimeMillis();
		System.out.println(b.contains(5));
		end=System.currentTimeMillis();
		System.out.println("HashSet Search Time = "+(end-start));
		TreeSet<Integer> c=new TreeSet<>(Arrays.asList(ar));
		start=System.currentTimeMillis();
		System.out.println(c.contains(5));
		end=System.currentTimeMillis();
		System.out.println("HashTree Search Time = "+(end-start));
		

	}

}
