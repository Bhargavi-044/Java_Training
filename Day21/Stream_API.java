package Day21;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Stream_API {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l=Arrays.asList(1,2,3,4,5);
		Stream<Integer> s1 =l.stream();
		s1.forEach(System.out::println);
		

	}

}
