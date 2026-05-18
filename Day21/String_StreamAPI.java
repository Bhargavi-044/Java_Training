package Day21;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;


public class String_StreamAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> l=Arrays.asList("Bhargavi","Chandu","Dhanya","Bhavana","Deeksha");
		Stream<String> s1=l.stream().filter(name->name.startsWith("B")).map(name->name.toUpperCase());
		s1.forEach(System.out::println);
		
		
		
				
	}

}
