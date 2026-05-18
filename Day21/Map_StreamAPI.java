package Day21;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;


public class Map_StreamAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l=Arrays.asList(1,2,3,4,5,6);
		Stream<Integer> s1 =l.stream();
		
		
		Stream<Integer> s2 =s1.filter( i-> i%2==0);
		s2.map(n->n*2)
		.forEach(System.out::println);

	}

}
