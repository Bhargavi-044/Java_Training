package Day21;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;


public class Filter_StreamAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l=Arrays.asList(1,2,3,4,5,6);
		Stream<Integer> s1 =l.stream();
		s1.filter( i-> i%2==0)
		.forEach(System.out::println);
		

	}

}
