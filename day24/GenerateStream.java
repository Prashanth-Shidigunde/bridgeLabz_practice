package day24;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.Stream.Builder;

public class GenerateStream {
	public static void main(String[] args) {
		//from collection
		List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
		Stream<String> stream = names.stream();
		System.out.println(stream);
		
		Stream<String> parallelStream = names.parallelStream();
		System.out.println(parallelStream);
		
		///from array
		String[] nameArray=names.toArray(new String[0]);
		Stream<String> stream2 = Arrays.stream(nameArray);
		Stream<String> of = Stream.of(nameArray);
		
		//Implicit Lambda Function
		names.forEach(n->System.out.println(n));
		names.stream().forEach(n->System.out.println(n));
		List<Integer> values=Arrays.asList(10,32,4,1,5,23,52,12);
		System.out.println(values);
//		Implicit Lambda Function to print doublr value
		Function<Integer,Double> value=Integer::doubleValue;
		values.stream().forEach(n->System.out.println(value.apply(n)));
		values.stream().map(value).forEach(n->System.out.println(n));
		
		List<Double> collect = values.stream().map(Integer::doubleValue).collect(Collectors.toList());
		System.out.println(collect);
//		
//		//Implicit lambda function to check even
		Predicate<Integer> predict=n->n%2==0;
		values.stream().forEach(n->System.out.println(predict.test(n)));
		values.stream().filter(n->n%2==0).forEach(System.out::println);
		
		//find peek even elemet
		Integer firstNum=values.stream().filter(predict).peek(n->System.out.println("Peek Even Number is "+n)).findFirst().orElse(null);
		System.out.println(firstNum);
		//find min and max
		Integer max=values.stream().filter(predict).max(Comparator.comparing(Integer::intValue)).orElse(null);
		System.out.println("max is "+max);
		Integer min=values.stream().filter(predict).min((n1,n2)->n1-n2).orElse(null);
		System.out.println("Min Value="+min);
	//find avearage count and sum
		Integer sum=values.stream().reduce(0, Integer::sum);
		long count=values.stream().count();
		System.out.println("avg of"+sum+"/"+count+"="+sum/count);
		
		boolean allEven=values.stream().allMatch(predict);
		boolean anyEven=values.stream().anyMatch(predict);
		boolean noneMatch=values.stream().noneMatch(predict);
		System.out.println(allEven+" "+anyEven+" "+noneMatch);
		
		//Ascending Order
		values.stream().sorted((n1,n2)->n1.compareTo(n2)).forEach(System.out::println);
		
		
		
	}

}
